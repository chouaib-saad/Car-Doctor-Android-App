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

public class AddCardFrag extends Fragment {

    TextView add_card_txt;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.add_card_frag, container, false);


        bindingViews(v);

        // Set up onBackPressed() behavior
        requireActivity().getOnBackPressedDispatcher().addCallback(getViewLifecycleOwner(), new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Navigate back to the previous fragment
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        add_card_txt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                openNextFragment();


            }
        });

        return v;



    } //onCreate end

    private void bindingViews(View v) {

        add_card_txt = v.findViewById(R.id.add_card_txt);
    }


    private void openNextFragment(){
        // Open the next fragment
        BookAppointmentFrag bookAppointmentFrag = new BookAppointmentFrag();
        FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
        transaction.replace(R.id.fragment_container, bookAppointmentFrag);
        transaction.addToBackStack(null);
        transaction.commit();
    }


}