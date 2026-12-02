package com.example.pz_19_bd_omel;

import static com.example.pz_19_bd_omel.Transform.parseIntOrDefault;
import static com.example.pz_19_bd_omel.UserStaticInfo.POSITION;
import static com.example.pz_19_bd_omel.UserStaticInfo.users;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class UserActivity extends AppCompatActivity {

    EditText NameTextView, StateTextView, AgeTextView;
    User activeUser;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user);

        // Получение передаваемого параметра
        int position = getIntent().getIntExtra(POSITION, 0);
        activeUser = users.get(position);
        Init();
        setUserInfo();
    }

    private void Init() {
        NameTextView = findViewById(R.id.NameTextView);
        StateTextView = findViewById(R.id.StateTextView);
        AgeTextView = findViewById(R.id.AgeTextView);
    }
    private void setUserInfo() {
        NameTextView.setText(activeUser.getName());
        StateTextView.setText(activeUser.getState());
        AgeTextView.setText(String.valueOf(activeUser.getAge()));
    }
    public void Back(View view) {
        onBackPressed();
    }

    public void Save(View view) {
        //изменяем параметры пользователя
        activeUser.setName(NameTextView.getText().toString());
        activeUser.setState(StateTextView.getText().toString());
        String age = AgeTextView.getText().toString();

        activeUser.setAge(parseIntOrDefault(age, activeUser.getAge()));
        //обновляем список
        MainActivity.UpdateListAndUserPanel(activeUser);
        //закрываем активность
        finish();
    }
}