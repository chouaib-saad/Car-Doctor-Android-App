package com.example.cardoctor.menu_frags;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.cardoctor.R;



public class ServicesFrag extends Fragment {


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.services_frag, container, false);


        setupButtons(v);



        return v;
    }





    private void setupButtons(View rootView) {
        setupButton(rootView, R.id.steering_repair_btn, "Steering Repair");
        setupButton(rootView, R.id.Battery_repair_btn, "Battery Repair");
        setupButton(rootView, R.id.Car_engine_repair_btn, "Car Engine Repair");
        setupButton(rootView, R.id.Car_Wash_btn, "Car Wash");
    }

    private void setupButton(View rootView, int buttonId, String serviceName) {
        ConstraintLayout button = rootView.findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Store the service name in SharedPreferences
                SharedPreferences preferences = getActivity().getPreferences(Context.MODE_PRIVATE);
                SharedPreferences.Editor editor = preferences.edit();
                editor.putString("selected_service", serviceName);
                editor.apply();

                // Open the next fragment
                ReservationFrag reservationFrag = new ReservationFrag();
                FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
                transaction.replace(R.id.fragment_container,reservationFrag);
                transaction.addToBackStack(null);
                transaction.commit();
            }
        });
    }



}