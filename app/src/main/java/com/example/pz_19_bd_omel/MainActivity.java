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
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Context context;
    LayoutInflater layoutInflater;
    ListView listView;

    static UserListAdapter userListAdapter;
    FrameLayout UserPanel;
    int positionActiveUser;
    static TextView NameTextView;
    static TextView StateTextView;
    static TextView AgeTextView;

    public static void UpdateListAndUserPanel(User user) {
        userListAdapter.notifyDataSetChanged();
        InitPanel(user);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        new UserStaticInfo();
        Init();
    }

    private void Init() {
        UserPanel = findViewById(R.id.userPanel);
        NameTextView = findViewById(R.id.NameTextView);
        StateTextView = findViewById(R.id.StateTextView);
        AgeTextView = findViewById(R.id.AgeTextView);

        listView = findViewById(R.id.listView);
        context = this;
        layoutInflater = LayoutInflater.from(context);

        users.add(new User("Иван", "Я устал", 19, 0));

        UserListAdapter userListAdapter = new UserListAdapter();
        listView.setAdapter(userListAdapter);
        userListAdapter = new UserListAdapter();
        listView.setAdapter(userListAdapter);
    }
    private void AddUsersInList() {
        users.add(new User("Иван", "Я устал", 19, 1));
        users.add(new User("Иван", "Я устал", 19, 1));
        users.add(new User("Иван", "Я устал", 19, 2));
    }

    public void GoToUserProfile(int position)
    {
        //намерение открыть UserActivity
        Intent intent = new Intent(context,UserActivity.class);
        intent.putExtra(POSITION, position);
        startActivity(intent);
    }
    public void BackToList(View view) {
        UserVisibility(false);
    }
    private void UserVisibility(boolean visible) {
        if(visible)
            UserPanel.setVisibility(View.VISIBLE);
        else
            UserPanel.setVisibility(View.GONE);
    }
    private static void InitPanel(User item) {
        NameTextView.setText(item.getName());
        StateTextView.setText(item.getState());
        AgeTextView.setText(String.valueOf(item.getAge()));
    }
    public void EditUser(View view)
    {
        GoToUserProfile(positionActiveUser);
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
            User currentUser = getItem(position);
            currentView = layoutInflater.inflate(R.layout.item_user, parent, false);

            TextView nameView = currentView.findViewById(R.id.NameTextView);
            TextView stateView = currentView.findViewById(R.id.StateTextView);


            //получем StateRound из currentView(который содержит R.layout.item_user)
            FrameLayout StateRound = currentView.findViewById(R.id.StateRound);
            //установка отображения статуса сигнала
            switch (currentUser.getStateSignal())
            {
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
            nameView.setText(currentUser.getName());
            stateView.setText(currentUser.getState());

            // Обработка клика по элементу списка
            currentView.setOnClickListener(v -> {
                positionActiveUser = position;
                InitPanel(getItem(position));
                UserVisibility(true);
            });
                return currentView;
        }
    }
}