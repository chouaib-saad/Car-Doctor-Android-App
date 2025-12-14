package com.example.cardoctor.menu_frags;

import android.os.Bundle;

import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.cardoctor.R;


public class BookAppointmentFrag extends Fragment {

    private TextView mark_txt,model_txt,date,package_txt,duration,booking_txt,amount_txt,duration_lb,total,cash;
    private TextView change_btn,pay_now_btn;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v =  inflater.inflate(R.layout.book_appointment_frag, container, false);
        bindingViews(v);

        // Set up onBackPressed() behavior
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Navigate back to the previous fragment
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });


        setDataInFields();

        pay_now_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openNextFragment();

            }
        });

        return v;

    }

    private void bindingViews(View view) {
        mark_txt = view.findViewById(R.id.select_mark_value);
        model_txt = view.findViewById(R.id.model_value);
        date = view.findViewById(R.id.date);
        package_txt = view.findViewById(R.id.package_txt);
        duration = view.findViewById(R.id.duration);
        booking_txt = view.findViewById(R.id.booking_txt);
        amount_txt = view.findViewById(R.id.amount_txt);
        duration_lb = view.findViewById(R.id.duration_lb);
        total = view.findViewById(R.id.total);
        cash = view.findViewById(R.id.textView32);
        change_btn = view.findViewById(R.id.change_btn);
        pay_now_btn = view.findViewById(R.id.pay_now_btn);
    }


    private void openNextFragment(){
        // Open the next fragment
        SuccessPaymentFrag successPaymentFrag = new SuccessPaymentFrag();
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, successPaymentFrag);
        transaction.addToBackStack(null);
        transaction.commit();
    }


    private void setDataInFields(){

    }


}