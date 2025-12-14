package com.example.cardoctor.onboardingscreens;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cardoctor.GetStarted;
import com.example.cardoctor.R;
import com.example.cardoctor.SplashScreen;

public class Onboarding1 extends AppCompatActivity {


    private static final String PREFS_NAME = "MyPrefs";
    private static final String KEY_FIRST_TIME = "firstTime";





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        TextView textView = findViewById(R.id.skip1);
        setContentView(R.layout.activity_onboarding1);


        SharedPreferences sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(KEY_FIRST_TIME, false);
        editor.apply();



        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Onboarding1.this, GetStarted.class);
                startActivity(intent);
            }
        });
        ImageView img = findViewById(R.id.next1);
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Onboarding1.this, Onboarding2.class);
                startActivity(intent);
            }
        });
    }
}