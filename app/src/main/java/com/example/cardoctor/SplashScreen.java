package com.example.cardoctor;

import androidx.appcompat.app.AppCompatActivity;
import com.example.cardoctor.Utility.ProgressBar;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;

import com.airbnb.lottie.LottieAnimationView;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.example.cardoctor.onboardingscreens.Onboarding1;
import com.example.cardoctor.onboardingscreens.Onboarding2;

@SuppressLint("CustomSplashScreen")
public class SplashScreen extends AppCompatActivity {
    private static final long SPLASH_TIMEOUT = 500; // 1// seconds
    TextView splash_text;
    LottieAnimationView splash_logo;
    ProgressBar progressBar;



    private SharedPreferences sharedPreferences;
    private static final String PREFS_NAME = "MyPrefs";
    private static final String KEY_FIRST_TIME = "firstTime";




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.white);
        setContentView(R.layout.splash_screen);


        sharedPreferences = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);

        bindingViews();


        progressBar = new ProgressBar(this);
        Animation fadeInAnimation = AnimationUtils.loadAnimation(SplashScreen.this, R.anim.fade_in);
        splash_logo.setVisibility(View.VISIBLE);
        splash_logo.setAnimation(fadeInAnimation);




            // Set a listener to detect the end of Lottie animation
            splash_logo.addAnimatorListener(new AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(Animator animation) {
                    // Show the textLogo with fade-in animation
                    splash_text.setVisibility(View.VISIBLE);
                    splash_text.startAnimation(fadeInAnimation);

                    // Delay starting the main activity
                    new Handler().postDelayed(new Runnable() {
                        @Override
                        public void run() {
                            startMainActivity();
                        }
                    }, SPLASH_TIMEOUT); // Delay in milliseconds before starting the main activity (adjust as needed)
                }
            });



    }

    private void bindingViews() {
        splash_logo = findViewById(R.id.splash_logo);
        splash_text = findViewById(R.id.splash_text);
    }


    private void startMainActivity() {
        progressBar.show();
        boolean isFirstTime = sharedPreferences.getBoolean(KEY_FIRST_TIME, true);


        if (isFirstTime) {

            startActivity(new Intent(SplashScreen.this, Onboarding1.class));
            finish();

        }else {
            startActivity(new Intent(SplashScreen.this, GetStarted.class));
            finish();

        }
    }


}