package com.example.cardoctor;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.os.Handler;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cardoctor.Utility.FieldValidator;
import com.example.cardoctor.Utility.NetworkChangeListener;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;

public class Login extends AppCompatActivity {


    /*
    NB :
    selected model is implemented here should be implemented in car regester interface
     */

    NetworkChangeListener networkChangeListener = new NetworkChangeListener();


    ProgressBar progressBar;
    private String selectedModel;
     private ImageView return_btn;
    private ConstraintLayout signin_btn;
    private EditText password_edt, email_edt;
    private TextView signup_btn,forgot_pwd_btn;



    @Override
    protected void onStart() {
        IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeListener,filter);
        super.onStart();
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.main_orange);
        setContentView(R.layout.login);

        progressBar = new ProgressBar(this);

        bindingViews();



        return_btn.setOnClickListener(v -> onBackPressed());


        signin_btn.setOnClickListener(v -> {

            progressBar.show();


            if (!FieldValidator.validatePassword(password_edt) | !FieldValidator.validateEmail(email_edt)) {

                progressBar.dismiss();
                //startActivity(new Intent(Login.this,Main.class));

                //account creation
            } else {


                //get the data from fields
                String email = email_edt.getText().toString().trim();
                String password = password_edt.getText().toString().trim();



                progressBar.show();
                singInTheUser(email,password);


            }

        });




        signup_btn.setOnClickListener(v -> {
            Toast.makeText(Login.this, "Not implemented yet..", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(Login.this,Register.class));
        });


        forgot_pwd_btn.setOnClickListener(v -> startActivity(new Intent(Login.this,ForgotPassword.class)));



    } //onCreate end








    private void startActivity(String selectedCar){
        progressBar.show();
        closeProgress();
    }


    private void closeProgress(){
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.dismiss();
            }
        }, 1000);
    }


    private void bindingViews() {
        return_btn = findViewById(R.id.return_btn);
        signin_btn = findViewById(R.id.signin_btn);
        password_edt = findViewById(R.id.password_edt);
        email_edt = findViewById(R.id.search_bar);
        signup_btn = findViewById(R.id.signup_btn);
        forgot_pwd_btn = findViewById(R.id.forgot_pwd_btn);
        progressBar.dismiss();
    }




    private void singInTheUser(String email,String password){

        FirebaseAuth.getInstance().signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // User authentication successful
                        // Proceed to the Main activity or display user data
                        //startActivity(new Intent(Login.this,Main.class));
                        startActivity(new Intent(Login.this,Main.class));
                        progressBar.dismiss();
                    } else {
                        // User authentication failed
                        Exception exception = task.getException();
                        if (exception instanceof FirebaseAuthInvalidCredentialsException) {
                            // Invalid credentials
                            Toast.makeText(Login.this, "Invalid phone number or password", Toast.LENGTH_SHORT).show();
                            progressBar.dismiss();

                        } else {
                            // Other errors
                            assert exception != null;
                            Toast.makeText(Login.this, "Authentication failed: " + exception.getMessage(), Toast.LENGTH_SHORT).show();
                            progressBar.dismiss();
                        }
                    }
                });


    }





}

