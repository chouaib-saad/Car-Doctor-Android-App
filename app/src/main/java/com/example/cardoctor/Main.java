package com.example.cardoctor;

import android.annotation.SuppressLint;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import com.etebarian.meowbottomnavigation.MeowBottomNavigation;
import com.example.cardoctor.Helpers.User;
import com.example.cardoctor.Utility.NetworkChangeListener;
import com.example.cardoctor.Utility.StatusBarColorUtil;
import com.example.cardoctor.menu_frags.HomeFrag;
import com.example.cardoctor.menu_frags.PaymentFrag;
import com.example.cardoctor.menu_frags.ServicesFrag;
import com.example.cardoctor.menu_frags.SettingsFrag;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

public class Main extends AppCompatActivity {
    private final int ID_SERVICES = 1;
    private final int ID_HOME = 2;
    private final int ID_PAYMENT = 3;
    private final int ID_SETTINGS = 4;
    private TextView userIdTextView, phoneNumberTextView, usernameTextView, emailTextView;
    private LinearLayout layout_payment_btn;
    private MeowBottomNavigation bottomNavigation;
    NetworkChangeListener networkChangeListener = new NetworkChangeListener();



    @Override
    protected void onStart() {
        IntentFilter filter = new IntentFilter(ConnectivityManager.CONNECTIVITY_ACTION);
        registerReceiver(networkChangeListener,filter);
        super.onStart();
        // Set default selected menu icon
        bottomNavigation.show(ID_HOME, true);
    }


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        StatusBarColorUtil.setStatusBarColor(this, R.color.main_orange);
        setContentView(R.layout.main);

        bindingData();


        // Retrieve user data from Firestore
        FirebaseFirestore.getInstance().collection("users")
                .document(getUserUid())
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        DocumentSnapshot document = task.getResult();
                        if (document.exists()) {
                            // User data found
                            User user = document.toObject(User.class);
                            // Populate text views with user data
                            populateTextViews(user);
                        } else {
                            // User data not found
                            userIdTextView.setText("User data not found");
                        }
                    } else {
                        // Error fetching user data
                        userIdTextView.setText("Error fetching user data");
                    }
                });



        layout_payment_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                Toast.makeText(Main.this, "proceed payment..", Toast.LENGTH_SHORT).show();


            }
        });




        bottomNavigation.add(new MeowBottomNavigation.Model(ID_HOME, R.drawable.home_icon_menu));
        bottomNavigation.add(new MeowBottomNavigation.Model(ID_SERVICES, R.drawable.car_repaire_buttom_menu));
        bottomNavigation.add(new MeowBottomNavigation.Model(ID_PAYMENT, R.drawable.payment_buttom_icon));
        bottomNavigation.add(new MeowBottomNavigation.Model(ID_SETTINGS, R.drawable.settings_buttom_icon));

        bottomNavigation.setOnClickMenuListener(item -> {
            switch (item.getId()) {
                case ID_HOME:
                    replaceFragment(new HomeFrag());
                    break;
                case ID_SERVICES:
                    replaceFragment(new ServicesFrag());
                    break;
                case ID_PAYMENT:
                    replaceFragment(new PaymentFrag());
                    break;
                case ID_SETTINGS:
                    replaceFragment(new SettingsFrag());
                    break;
            }
            return null;
        });

        // Set default selected menu icon
        bottomNavigation.show(ID_HOME, true);




}  //onCreate end


    private void bindingData() {
        //userIdTextView = findViewById(R.id.user_id_text_view);
        //phoneNumberTextView = findViewById(R.id.phone_number_text_view);
        usernameTextView = findViewById(R.id.username_text_view);
        layout_payment_btn = findViewById(R.id.layout_payment_btn);
        //emailTextView = findViewById(R.id.email_text_view);
        bottomNavigation = findViewById(R.id.bottom_nav);
    }

    @SuppressLint("SetTextI18n")
    private void populateTextViews(User user) {
        //userIdTextView.setText("User ID: " + user.getUserId());
        //phoneNumberTextView.setText("Phone Number: " + user.getPhoneNumber());
        usernameTextView.setText(user.getUsername());
        //emailTextView.setText("Email: " + user.getEmail());
    }










    private String getUserUid(){
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        assert user != null;
        return user.getUid();

    }


    private void replaceFragment(Fragment fragment) {
        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, fragment);
        transaction.addToBackStack(null);
        transaction.commit();
    }



}
