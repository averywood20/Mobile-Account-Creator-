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

import com.example.assignment04.databinding.FragmentProfileBinding;
import com.example.assignment04.databinding.FragmentUpdateProfileBinding;

public class UpdateProfileFragment extends Fragment {


    private static final String ARG_PARAM_USER = "user";
    private User uUser;

    public UpdateProfileFragment() {
        // Required empty public constructor
    }


    public static UpdateProfileFragment newInstance(User user) {
        UpdateProfileFragment fragment = new UpdateProfileFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_USER, user);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            uUser = (User) getArguments().getSerializable(ARG_PARAM_USER);
        }
    }

    FragmentUpdateProfileBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        binding = FragmentUpdateProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.editTextName2.setText(uUser.getName());
        binding.editTextTextEmailAddress2.setText(uUser.getEmail());
        for (int i = 0; i < binding.updateRadioGroup.getChildCount(); i++) {
            RadioButton rb = (RadioButton) binding.updateRadioGroup.getChildAt(i);
            if (rb.getText().toString().equals(uUser.getRole())) {
                rb.setChecked(true);
                break;
            }
        }

        binding.buttonSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String name = binding.editTextName2.getText().toString().trim();
                String email = binding.editTextTextEmailAddress2.getText().toString().trim();
                int selectedID = binding.updateRadioGroup.getCheckedRadioButtonId();

                if(name.isEmpty()){
                    Toast.makeText(getActivity(), "Name is Required", Toast.LENGTH_SHORT).show();
                } else if (email.isEmpty()) {
                    Toast.makeText(getActivity(), "Email is Required", Toast.LENGTH_SHORT).show();
                } else if (selectedID == -1) {
                    Toast.makeText(getActivity(), "Role is Required", Toast.LENGTH_SHORT).show();
                }else{
                    RadioButton selectedRadioButton = binding.updateRadioGroup.findViewById(selectedID);
                    String role = selectedRadioButton.getText().toString();

                    User userUpdated = new User(name, email, role);
                    uListener.sendUpdatedUser(userUpdated);
                }
            }
        });

        binding.buttonCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                uListener.cancelUpdate();
            }
        });
    }

    UpdateProfileFragmentListener uListener;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        uListener = (UpdateProfileFragmentListener) context;
    }
    interface UpdateProfileFragmentListener{
        void sendUpdatedUser(User user);
        void cancelUpdate();
    }


}