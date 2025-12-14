package com.example.cardoctor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;

import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;

public class GetStarted extends AppCompatActivity {

    ConstraintLayout buttonEnglish,buttonArabic;

    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.seconde_orange);
        setContentView(R.layout.get_started);

        progressBar = new ProgressBar(this);
        bindingViews();


        buttonArabic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressBar.show();
                //startActivity(new Intent(GetStarted.this,SelectCar.class));
                startActivity(new Intent(GetStarted.this,SelectCar.class));
                closeProgress();

            }
        });

        buttonEnglish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressBar.show();
                //startActivity(new Intent(GetStarted.this,SelectCar.class));
                startActivity(new Intent(GetStarted.this,SelectCar.class));
                closeProgress();


            }
        });

    }


    private void bindingViews() {
        buttonEnglish = findViewById(R.id.english_btn);
        buttonArabic  = findViewById(R.id.arabic_btn);
        progressBar.dismiss();
    }


    private void closeProgress(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.dismiss();
            }
        }, 1000);
    }

}