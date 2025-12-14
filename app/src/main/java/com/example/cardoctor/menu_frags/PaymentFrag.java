package com.example.cardoctor.menu_frags;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.cardoctor.R;

public class PaymentFrag extends Fragment {

    ConstraintLayout payment_layout,error_layout;
    TextView next_btn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v =  inflater.inflate(R.layout.payment_frag, container, false);


        bindingViews(v);


        // Set up onBackPressed() behavior
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Navigate back to the previous fragment
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        next_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });


        return v;







    } //en create end












    private void bindingViews(View v){
        payment_layout = v.findViewById(R.id.payment_layout);
        error_layout = v.findViewById(R.id.error_layout);
        next_btn = v.findViewById(R.id.next_btn);
    }



}