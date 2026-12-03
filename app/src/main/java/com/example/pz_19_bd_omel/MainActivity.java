package com.example.pz_19_bd_omel;

import static com.example.pz_19_bd_omel.UserStaticInfo.POSITION;
import static com.example.pz_19_bd_omel.UserStaticInfo.users;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class MainActivity extends AppCompatActivity {

    //ListView
    ListView listView;
    //контекст
    Context context;
    LayoutInflater layoutInflater;
    //адаптер для отображения
    static UserListAdapter userListAdapter;
    //Панель профиля пользователя
    FrameLayout UserPanel;
    static TextView NameTextView, StateTextView, AgeTextView;

    int positionActiveUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        new UserStaticInfo();
        Init();
    }

    private void Init() {
        //инициализируем UserPanel
        UserPanel = findViewById(R.id.userPanel);
        NameTextView = findViewById(R.id.NameTextView);
        StateTextView = findViewById(R.id.StateTextView);
        AgeTextView = findViewById(R.id.AgeTextView);
        //получаем ListView
        listView = findViewById(R.id.listView);
        //инициализируем контекст
        context = this;
        //инициализируем LayoutInflater
        layoutInflater = LayoutInflater.from(context);
        //инициализируем адаптер
        userListAdapter = new UserListAdapter();
        //устанавливаем адаптер
        listView.setAdapter(userListAdapter);
        Button buttonOpenChat = findViewById(R.id.buttonOpenChat);
        buttonOpenChat.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ChatActivity.class);
            startActivity(intent);
        });

        //добавление
        context = this;
        layoutInflater = LayoutInflater.from(context);
        listView = findViewById(R.id.listView);
        userListAdapter = new UserListAdapter();
        listView.setAdapter(userListAdapter);
        DatabaseReference usersRef = FirebaseDatabase.getInstance().getReference("UsersProfileInfo");
        usersRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot snapshot) {
                // Очищаем старый список (убираем "Иванов")
                UserStaticInfo.users.clear();

                for (DataSnapshot child : snapshot.getChildren()) {
                    String id = child.getKey();
                    String name = child.child("name").getValue(String.class);
                    String state = child.child("state").getValue(String.class);
                    Integer age = child.child("age").getValue(Integer.class);

                    // Если поля есть — добавляем
                    if (name != null && state != null && age != null) {
                        User user = new User(name, state, age, 1);
                        UserStaticInfo.users.add(user);
                    }
                }
                // Обновляем список на экране
                userListAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(DatabaseError error) {
                Toast.makeText(MainActivity.this, "Ошибка загрузки: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }

    public void BackToList(View view) {
        UserVisibility(false);
    }

    private void UserVisibility(boolean visible) {
        if (visible)
            UserPanel.setVisibility(View.VISIBLE);
        else
            UserPanel.setVisibility(View.GONE);
    }

    public void EditUser(View view) {
        GoToUserProfile(positionActiveUser);
    }

    public void GoToUserProfile(int position) {
        //Намерение открытия UserActivity
        Intent intent = new Intent(context, UserActivity.class);
        //Передаём в активность позицию элемента списка
        intent.putExtra(POSITION, position);
        startActivity(intent);
    }

    public static void UpdateListAndUserPanel(User user) {
        //обновление ListView
        userListAdapter.notifyDataSetChanged();
        InitPanel(user);
    }

    private static void InitPanel(User item) {
        NameTextView.setText(item.getName());
        StateTextView.setText(item.getState());
        AgeTextView.setText(String.valueOf(item.getAge()));
    }

    private class UserListAdapter extends BaseAdapter {

        @Override
        public int getCount() {
            return users.size();
        }

        @Override
        public User getItem(int position) {
            return users.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        @SuppressLint("ViewHolder")
        @Override
        public View getView(final int position, View currentView, ViewGroup parent) {
            //пользователь из списка
            User currentUser = getItem(position);
            //"наполняем" view разметкой "item_user"
            currentView = layoutInflater.inflate(R.layout.item_user, parent, false);

            //получим NameTextView из currentView(который содержит R.layout.item_user)
            TextView nameView = currentView.findViewById(R.id.NameTextView);
            //получим StateTextView из currentView(который содержит R.layout.item_user)
            TextView stateView = currentView.findViewById(R.id.StateTextView);

            //получим StateRound из currentView(который содержит R.layout.item_user)
            FrameLayout StateRound = currentView.findViewById(R.id.StateRound);
            //установка отображения статуса сигнала
            switch (currentUser.getStateSignal()) {
                case 0:
                    StateRound.setBackgroundResource(R.drawable.back_offline);
                    break;
                case 1:
                    StateRound.setBackgroundResource(R.drawable.back_online);
                    break;
                case 2:
                    StateRound.setBackgroundResource(R.drawable.back_departed);
                    break;
            }

            //устанавливаем нужный текст
            nameView.setText(currentUser.getName());
            stateView.setText(currentUser.getState());

            //назначаем событие при клике
            currentView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    positionActiveUser = position;
                    InitPanel(getItem(position));
                    UserVisibility(true);
                }
            });
            //возвращаем отображаемый элемент списка
            return currentView;
        }
    }
}
