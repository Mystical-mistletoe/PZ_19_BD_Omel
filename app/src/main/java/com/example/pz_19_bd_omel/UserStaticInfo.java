package com.example.pz_19_bd_omel;

import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
    public final static String LOGIN = "login";
    public final static String USERS_SIGN_IN_INFO = "UsersSignInInfo";
    public final static String USERS_PROFILE_INFO = "UsersProfileInfo";
    public final static String PASSWORD = "password";
    public final static String PROFILE_ID = "profileId";
    public final static String NAME = "name";
    public final static String AGE = "age";
    public final static String STATE = "state";
    public static String profileId;
    public static List<User> users = new ArrayList<>();
    public final static String POSITION = "position";
    public UserStaticInfo() {
        // Конструктор наполняет список, если он пуст
        if (users.size() == 0) {
            AddUsersInList();
        }
    }
    private void AddUsersInList()
    {
        users.add(new User("Иван", "Я устал", 19, 0));
        users.add(new User("Иван", "Я устал", 19, 1));
        users.add(new User("Иван", "Я устал", 19, 2));
        users.add(new User("Иван", "Я устал", 19, 0));
    }
}
