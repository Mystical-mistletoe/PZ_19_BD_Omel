package com.example.pz_19_bd_omel;

import static com.example.pz_19_bd_omel.UserStaticInfo.LOGIN;
import static com.example.pz_19_bd_omel.UserStaticInfo.PASSWORD;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Vibrator;

public class Transform {
    public static final String APP_PREFERENCES = "mysettings";
    public static Boolean StringNoNull(String string){
        if (string==null)
            return false;
        else return string.length() != 0;
    }

    public static void Vibrate(Context context)
    {
        long mills = 100L;
        Vibrator vibrator = (Vibrator) context.getSystemService(Context.VIBRATOR_SERVICE);
        if (vibrator.hasVibrator()) {
            vibrator.vibrate(mills);
        }
    }

    // Метод сохранения логина и пароля
    public static void saveUser(SharedPreferences sp, String login, String password) {
        SharedPreferences.Editor e = sp.edit();
        e.putString(LOGIN, login);
        e.putString(PASSWORD, password);
        e.apply();
    }
    public static int parseIntOrDefault(String whatParse, int defaultValue) {
        int parse;
        //проверяем на возможность перевода
        try {
            parse = Integer.parseInt(whatParse);
        } catch (NumberFormatException e) {
            //устанавливаем defaultValue если не получилось
            parse = defaultValue;
        }
        return parse;
    }
}
