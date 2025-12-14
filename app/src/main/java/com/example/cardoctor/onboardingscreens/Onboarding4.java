package com.example.cardoctor.onboardingscreens;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.cardoctor.GetStarted;
import com.example.cardoctor.R;

public class Onboarding4 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_onboarding4);
        TextView textView = findViewById(R.id.skip4);
        textView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Onboarding4.this, GetStarted.class);
                startActivity(intent);
            }
        });
        ImageView img = findViewById(R.id.next4);
        img.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Onboarding4.this, GetStarted.class);
                startActivity(intent);
            }
        });
    }
}