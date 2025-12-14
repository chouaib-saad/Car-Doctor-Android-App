package com.example.cardoctor.menu_frags;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.TextView;

import com.example.cardoctor.R;

public class PaymentMethod extends Fragment {

    private RadioButton rbAddCard, rbPaypal, rbApple;
    ConstraintLayout addCardLayout,paypalLayout,applePayLayout;
    private TextView nextBtn;
    private SharedPreferences sharedPreferences;
    private static final String PREF_SELECTED_PAYMENT_METHOD = "selected_payment_method";


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.payment_method_frag, container, false);

        bindingViews(v);


        // Set up onBackPressed() behavior
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Navigate back to the previous fragment
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });


        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedPaymentMethod = "";
                if (rbAddCard.isChecked()) {
                    selectedPaymentMethod = "Add Card";
                } else if (rbPaypal.isChecked()) {
                    selectedPaymentMethod = "Paypal";
                } else if (rbApple.isChecked()) {
                    selectedPaymentMethod = "Apple Pay";
                }

                // Save the selected payment method to SharedPreferences
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putString(PREF_SELECTED_PAYMENT_METHOD, selectedPaymentMethod);
                editor.apply();

                openNextFragment();
            }
        });



        // For Add Card ConstraintLayout
        addCardLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rbAddCard.setChecked(true);
                rbPaypal.setChecked(false);
                rbApple.setChecked(false);
            }
        });

// For Paypal ConstraintLayout
        paypalLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rbPaypal.setChecked(true);
                rbApple.setChecked(false);
                rbAddCard.setChecked(false);
            }
        });

// For Apple Pay ConstraintLayout
        applePayLayout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rbApple.setChecked(true);
                rbPaypal.setChecked(false);
                rbAddCard.setChecked(false);
            }
        });







        return v;
    }

    private void bindingViews(View v) {


        sharedPreferences = requireActivity().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE);
        rbAddCard = v.findViewById(R.id.rdbtn_addCard);
        rbPaypal = v.findViewById(R.id.rbPaypal);
        rbApple = v.findViewById(R.id.rbApple);
        nextBtn = v.findViewById(R.id.next_btn);
        addCardLayout = v.findViewById(R.id.addCardBtn);
        paypalLayout = v.findViewById(R.id.paypal_button);
        applePayLayout = v.findViewById(R.id.appleButton);
        addCardLayout =  v.findViewById(R.id.addCardBtn);
        paypalLayout = v.findViewById(R.id.paypal_button);
        applePayLayout = v.findViewById(R.id.appleButton);




    }


    private void openNextFragment(){
        // Open the next fragment
        AddCardFrag addCardFrag = new AddCardFrag();
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, addCardFrag);
        transaction.addToBackStack(null);
        transaction.commit();
    }
}