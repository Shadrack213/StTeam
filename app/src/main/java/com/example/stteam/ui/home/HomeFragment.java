package com.example.stteam.ui.home;


import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import com.example.stteam.databinding.FragmentHomeBinding;

public class HomeFragment extends Fragment {


    private FragmentHomeBinding binding;
    Button News,Home,Contact,Registration;
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {


        binding = FragmentHomeBinding.inflate(inflater, container, false);
        View root = binding.getRoot();

        News  = binding.news;
        News();
        Home  = binding.home;
        Home();
        Contact  = binding.contact;
        Contact();
        Registration = binding.registration;
        Registration();
        return root;
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }


    public void News(){

        News.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(),com.example.stteam.TeamNews.News.class);
                startActivity(intent);
            }
        });
    }


    public void Home(){

        Home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(),com.example.stteam.TeamNews.News.class);
                startActivity(intent);
            }
        });
    }


    public void Contact(){

        Contact.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(),com.example.stteam.ContactPage.Contact.class);
                startActivity(intent);
            }
        });
    }

    public void Registration(){

        Registration.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getActivity(),com.example.stteam.ui.Registration.RegistrationFragment.class);
                startActivity(intent);
            }
        });
    }




}