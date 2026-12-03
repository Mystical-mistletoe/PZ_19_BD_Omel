package com.example.pz_19_bd_omel;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;


import androidx.appcompat.app.AppCompatActivity;


import android.os.Handler;

public class LoadedUserDataActivity extends AppCompatActivity {

    MediaPlayer mPlayer;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loaded_user_data);
        Init();
    }
    private void Init(){
        mPlayer = MediaPlayer.create(this,R.raw.noise);
        //устанавливаемгромкость
        mPlayer.setVolume(0.2f,0.2f);
        mPlayer.setLooping(true);
        mPlayer.start();
        // Через 3 секунды переходим на MainActivity
        new Handler().postDelayed(() -> {
            startActivity(new Intent(this, MainActivity.class));
            finish(); // закрываем экран загрузки, чтобы назад нельзя было вернуться
        }, 3000);
    }
    @Override
    protected void onStart(){
        super.onStart();
        if(mPlayer!=null){
            mPlayer.start();
        }
    }
    @Override
    protected void onPause(){
        super.onPause();
        if(mPlayer.isPlaying()){
            mPlayer.pause();
        }
    }
    @Override
    public void onDestroy(){
        super.onDestroy();
        if(mPlayer.isPlaying()){
            mPlayer.stop();
        }
    }
    @Override
    public void onStop(){
        super.onStop();
        if(mPlayer.isPlaying()){
            mPlayer.stop();
        }
    }
}