package com.example.pz_19_bd_omel;

import static com.example.pz_19_bd_omel.Transform.APP_PREFERENCES;
import static com.example.pz_19_bd_omel.Transform.StringNoNull;
import static com.example.pz_19_bd_omel.Transform.Vibrate;
import static com.example.pz_19_bd_omel.Transform.saveUser;
import static com.example.pz_19_bd_omel.UserStaticInfo.LOGIN;
import static com.example.pz_19_bd_omel.UserStaticInfo.PASSWORD;
import static com.example.pz_19_bd_omel.UserStaticInfo.PROFILE_ID;
import static com.example.pz_19_bd_omel.UserStaticInfo.USERS_SIGN_IN_INFO;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import android.widget.TabHost;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.firebase.Firebase;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class SignActivity extends AppCompatActivity {
    private EditText LoginTextView, PasswordTextView;
    private EditText NewLoginTextView, NewPasswordTextView, NewAgeTextView,
            NewNameTextView, NewStateTextView;
    private String getLogin() {
        return LoginTextView.getText().toString();
    }
    FirebaseDatabase database = FirebaseDatabase.getInstance();
    private static final String USERS_SIGN_IN_INFO = "UsersSignInInfo";
    private static final String USERS_PROFILE_INFO = "UsersProfileInfo";
    private static final String PASSWORD = "password";
    private static final String PROFILE_ID = "profileId";
    private static final String AGE = "age";
    private static final String NAME = "name";
    private static final String STATE = "state";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign);
        Init();

        //CheckSignInInfo();
    }
    // Метод проверки сохраненных данных
    private void CheckSignInInfo() {
        SharedPreferences sp = getSharedPreferences(APP_PREFERENCES,
                Context.MODE_PRIVATE);
        String login = sp.getString(LOGIN, "");
        String password = sp.getString(PASSWORD, "");
        LoginTextView.setText(login);
        PasswordTextView.setText(password);
        SignIn();
    }
    private void Init() {
        TabHost tabHost = findViewById(R.id.tabHost);
        tabHost.setup();

        TabHost.TabSpec tabSpec = tabHost.newTabSpec("tag1");

        //вкладка вход
        tabSpec.setContent(R.id.tabSignIn);
        tabSpec.setIndicator("Вход");

        //добавляем в панель вкладок
        tabHost.addTab(tabSpec);

        //вкладка регистрация
        tabSpec = tabHost.newTabSpec("tag2");
        tabSpec.setContent(R.id.tabSignUp);
        tabSpec.setIndicator("Регистрация");
        tabHost.addTab(tabSpec);

        tabHost.setCurrentTab(0);

        LoginTextView = findViewById(R.id.LoginTextView);
        PasswordTextView = findViewById(R.id.PasswordTextView);

        NewLoginTextView = findViewById(R.id.NewLoginTextView);
        NewPasswordTextView = findViewById(R.id.NewPasswordTextView);
        NewAgeTextView = findViewById(R.id.NewAgeTextView);
        NewNameTextView = findViewById(R.id.NewNameTextView);
        NewStateTextView = findViewById(R.id.NewStateTextView);
    }

    private String getNewLogin() { return NewLoginTextView.getText().toString(); }
    private String getNewPassword() { return NewPasswordTextView.getText().toString(); }
    private String getNewName() { return NewNameTextView.getText().toString(); }
    private String getNewState() { return NewStateTextView.getText().toString(); }
    private int getNewAge() { return Transform.parseIntOrDefault(NewAgeTextView.getText()
            .toString(), 0); }
    private boolean StringNoNull(String text) {
        return text != null && !text.trim().isEmpty();
    }
    private void Vibrate(Context context) {
        Vibrator v = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (v != null) {
            v.vibrate(500);
        }
    }
    private boolean EditTextNoNullWithAnimation(EditText animationTextView) {
        boolean NoNullText = !animationTextView.getText().toString().trim().isEmpty();
        if (!NoNullText) {
            Animation animation = AnimationUtils.loadAnimation(this,
                    R.anim.error_edit);
            animationTextView.startAnimation(animation);
        }
        return NoNullText;
    }
    public void SignUp(View view) {
        if (EditTextNoNullWithAnimation(NewLoginTextView) &
                EditTextNoNullWithAnimation(NewPasswordTextView) &
                EditTextNoNullWithAnimation(NewNameTextView) &
                EditTextNoNullWithAnimation(NewStateTextView)) {

            FirebaseDatabase database1 = FirebaseDatabase.getInstance();
            DatabaseReference myRef = database1.getReference(USERS_SIGN_IN_INFO).child(getNewLogin());
            myRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                    if(!dataSnapshot.child(PASSWORD).exists())
                    {
                        FirebaseDatabase database = FirebaseDatabase.getInstance();
                        String id = database.getReference(USERS_PROFILE_INFO).push().getKey();
                        String login = getNewLogin();
                        database.getReference(USERS_SIGN_IN_INFO).child(login).child(PASSWORD)
                                .setValue(getNewPassword());
                        database.getReference(USERS_SIGN_IN_INFO).child(login).child(PROFILE_ID)
                                .setValue(id);
                        database.getReference(USERS_PROFILE_INFO).child(id).child(AGE).
                                setValue(getNewAge());
                        database.getReference(USERS_PROFILE_INFO).child(id).child(NAME)
                                .setValue(getNewName());
                        database.getReference(USERS_PROFILE_INFO).child(id).child(STATE)
                                .setValue(getNewState());
                        goNext(id, login, getNewPassword());
                    }
                    else {
                        Toast.makeText(SignActivity.this,
                                getResources().getText(R.string.UserExistMessage),
                                Toast.LENGTH_SHORT).show();
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {

                }
            });
        }
        else {
            Vibrate(this);
            Toast.makeText(this,
                    getResources().getText(R.string.parametersMessage),
                    Toast.LENGTH_SHORT).show();
        }
        
    }
    public void SignIn(View view) {
        SignIn();
    }
    public void SignIn() {
        if (EditTextNoNullWithAnimation(LoginTextView)
                & EditTextNoNullWithAnimation(PasswordTextView))
        {
            FirebaseDatabase database = FirebaseDatabase.getInstance();
            DatabaseReference myRef = database.getReference(USERS_SIGN_IN_INFO);
            myRef.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(DataSnapshot dataSnapshot) {
                    String login = getLogin();
                    Object value = dataSnapshot.child(login).child(PASSWORD).getValue();
                    if(value!=null)
                    {
                        if(value.toString().equals(getPassword()))
                        {
                            goNext(dataSnapshot.child(PROFILE_ID).toString(), login, getPassword());
                        }
                        else CantSignIn();
                    }
                }
                @Override
                public void onCancelled(DatabaseError error) {
                }
            });
        }
        else
        {
            Vibrate(SignActivity.this);
            Toast.makeText(SignActivity.this,
                    getResources().getText(R.string.NullParametersMessage),
                    Toast.LENGTH_SHORT).show();
        }
    }
    private String getPassword() { return PasswordTextView.getText().toString(); }
    private void CantSignIn() {
        Toast.makeText(SignActivity.this,
                getResources().getText(R.string.CantSignInMessage),
                Toast.LENGTH_SHORT).show();
    }
    private void goNext(String profileId, String login, String password) {

        saveUser(getSharedPreferences(APP_PREFERENCES, Context.MODE_PRIVATE)
                , login, password);
        UserStaticInfo.profileId = profileId;
        // к LoadedUserDataActivity
        Intent intent = new Intent(this, LoadedUserDataActivity.class);
        startActivity(intent);
        finish();
    }
}