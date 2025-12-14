package com.example.cardoctor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.cardoctor.Utility.FieldValidator;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;

public class ForgotPassword extends AppCompatActivity {

    private ImageView returnButton;
    ProgressBar progressBar;
    private ConstraintLayout submit_btn;
    private EditText number_edt;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.main_orange);
        setContentView(R.layout.forgot_password);

        bindingViews();
        progressBar = new ProgressBar(this);



        returnButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });


        submit_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                progressBar.show();
                if(!FieldValidator.validatePhone(number_edt)){
                    progressBar.dismiss();
                    return;
                }

                Toast.makeText(ForgotPassword.this, "Not Implemented yet..", Toast.LENGTH_SHORT).show();
                progressBar.dismiss();
            }
        });


    }








    private void bindingViews() {
        returnButton = findViewById(R.id.return_btn);
        submit_btn = findViewById(R.id.submit_btn);
        number_edt = findViewById(R.id.search_bar);
    }







}