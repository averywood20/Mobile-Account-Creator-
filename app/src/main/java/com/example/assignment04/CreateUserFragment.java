package com.example.assignment04;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.Toast;

import com.example.assignment04.databinding.FragmentCreateUserBinding;


public class CreateUserFragment extends Fragment {


    public CreateUserFragment() {
        // Required empty public constructor
    }

    FragmentCreateUserBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentCreateUserBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        getActivity().setTitle("CreateUser");


        binding.buttonNext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = binding.enterName.getText().toString().trim();
                String email = binding.editTextTextEmailAddress.getText().toString().trim();
                String role = "Student";
                int selectedID = binding.roleRadioGroup.getCheckedRadioButtonId();
                if(selectedID == R.id.radioButtonEmployee){
                    role = "Employee";
                } else if(selectedID == R.id.radioButtonOther){
                    role = "Other";
                }else if(selectedID == R.id.radioButtonStudent){
                    role = "Student";
                }
                
                if(name.isEmpty()){
                    Toast.makeText(getActivity(), "Name is Required", Toast.LENGTH_SHORT).show();
                } else if (email.isEmpty()) {
                    Toast.makeText(getActivity(), "Email is Required", Toast.LENGTH_SHORT).show();
                } else if (selectedID == -1) {
                    Toast.makeText(getActivity(), "Role is Required", Toast.LENGTH_SHORT).show();
                }else{
                    User user = new User(name, email, role);
                    cListener.goToProfile(user);
                }

            }
        });
    }
    CreateUserFragmentListener cListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        cListener = (CreateUserFragmentListener) context;
    }

    interface CreateUserFragmentListener{
        void goToProfile(User user);
    }
}