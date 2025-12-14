package com.example.cardoctor;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;

import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.cardoctor.Utility.FieldValidator;
import com.example.cardoctor.Utility.NetworkChangeListener;
import com.example.cardoctor.Utility.ProgressBar;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;

import java.util.concurrent.TimeUnit;

public class Register extends AppCompatActivity {


    ProgressBar progressBar;
    private ImageView return_btn;
    private ConstraintLayout register_btn;
    private TextView login_btn;
    private EditText password_edt, number_edt,username_etd,email_etd,confirm_pwd_etd;


    NetworkChangeListener networkChangeListener = new NetworkChangeListener();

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
        setContentView(R.layout.register);

        bindingViews();

        progressBar = new ProgressBar(this);

        return_btn.setOnClickListener(v -> onBackPressed());

/*
        // Disable application verification for testing
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance();
        FirebaseAuthSettings firebaseAuthSettings = firebaseAuth.getFirebaseAuthSettings();
        firebaseAuthSettings.setAppVerificationDisabledForTesting(true);


 */


        register_btn.setOnClickListener(v -> {

            progressBar.show();


            if (!FieldValidator.validateConfPassword(password_edt,confirm_pwd_etd) | !FieldValidator.validatePassword(password_edt) | !FieldValidator.validateEmail(email_etd) | !FieldValidator.validatePhone(number_edt) | !FieldValidator.validateName(username_etd)) {
                progressBar.dismiss();


                //account creation
            } else {

                //get the data from fields
                String number = number_edt.getText().toString().trim();
                String PhNumber = "+216"+number;
                verifyPhoneNumber(PhNumber);


            }

        });



        login_btn.setOnClickListener(v -> {

            onBackPressed();

        });





    } //OnCeate end



    private void bindingViews() {
        return_btn = findViewById(R.id.return_btn);
        register_btn = findViewById(R.id.register_btn);
        login_btn = findViewById(R.id.login_btn);
        password_edt = findViewById(R.id.password_edt);
        number_edt = findViewById(R.id.search_bar);
        confirm_pwd_etd = findViewById(R.id.confirm_pdw_edt);
        username_etd = findViewById(R.id.username_edt);
        email_etd = findViewById(R.id.email_edt);
        //progressBar.dismiss();
    }






    private void verifyPhoneNumber(String phoneNumber) {
        PhoneAuthProvider.getInstance().verifyPhoneNumber(
                phoneNumber,
                60,
                TimeUnit.SECONDS,
                this,
                new PhoneAuthProvider.OnVerificationStateChangedCallbacks() {
                    @Override
                    public void onVerificationCompleted(PhoneAuthCredential credential) {
                        // Automatic verification or instant verification completed
                        signInWithPhoneAuthCredential(credential);
                    }

                    @Override
                    public void onVerificationFailed(FirebaseException e) {
                        // Handle error
                        Toast.makeText(Register.this, "Limit reached, please try again later"+e.getMessage(), Toast.LENGTH_SHORT).show();
                        progressBar.dismiss();
                    }

                    @Override
                    public void onCodeSent(@NonNull String verificationId,
                                           PhoneAuthProvider.ForceResendingToken token) {
                        // Code sent to the provided phone number
                        // Save verification ID and token
                        // Proceed to OTP verification screen
                        // You can use the verification ID to sign in later

                        // Save verification ID and token (you can store them in class fields if needed)
                        String mVerificationId = verificationId;
                        PhoneAuthProvider.ForceResendingToken mResendToken = token;


                        // Proceed to OTP verification screen (start a new activity or show a dialog)
                        Intent otpVerificationIntent = new Intent(Register.this, OTP_Verification.class);
                        otpVerificationIntent.putExtra("verificationId", verificationId);
                        otpVerificationIntent.putExtra("verificationToken",mResendToken.toString());

                        //user data
                        otpVerificationIntent.putExtra("phoneNumber",phoneNumber.substring(4));
                        otpVerificationIntent.putExtra("email",email_etd.getText().toString().trim());
                        otpVerificationIntent.putExtra("username",username_etd.getText().toString().trim());
                        otpVerificationIntent.putExtra("password",password_edt.getText().toString().trim());
                        progressBar.dismiss();
                        startActivity(otpVerificationIntent);


                    }
                });
    }






    private void signInWithPhoneAuthCredential(PhoneAuthCredential credential) {
        FirebaseAuth.getInstance().signInWithCredential(credential)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        // Phone authentication successful
                        Toast.makeText(this, "open Main activity", Toast.LENGTH_SHORT).show();
                        progressBar.dismiss();

                    } else {
                        // Handle error
                        Toast.makeText(this, "Phone authentication failed", Toast.LENGTH_SHORT).show();
                        progressBar.dismiss();

                    }
                });
    }




}