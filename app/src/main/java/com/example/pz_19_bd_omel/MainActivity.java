package com.example.pz_19_bd_omel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

import kotlin.Suppress;

public class MainActivity extends AppCompatActivity {

    Context context;
    LayoutInflater layoutInflater;
    ListView listView;
    List<User> users = new ArrayList<>();
    UserListAdapter userListAdapter;
    FrameLayout UserPanel;
    TextView NameTextView, StateTextView,AgeTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        AddUsersInList();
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
    public void BackToList(View view) {
        UserVisibility(false);
    }
    private void UserVisibility(boolean visible) {
        if(visible)
            UserPanel.setVisibility(View.VISIBLE);
        else
            UserPanel.setVisibility(View.GONE);
    }
    private void InitPanel(User item) {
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
                InitPanel(getItem(position));
                UserVisibility(true);
            });

            return currentView;
        }
    }
}