package com.example.pz_19_bd_omel;

import java.util.ArrayList;
import java.util.List;

public class UserStaticInfo {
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
