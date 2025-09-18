package com.example.assignment04;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.provider.ContactsContract;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.assignment04.databinding.FragmentProfileBinding;


public class ProfileFragment extends Fragment {

    private static final String ARG_PARAM_User = "ARG_PARAM_User";
    private User mUser;

    public ProfileFragment() {
        // Required empty public constructor
    }

    public static ProfileFragment newInstance(User user) {
        ProfileFragment fragment = new ProfileFragment();
        Bundle args = new Bundle();
        args.putSerializable(ARG_PARAM_User, user);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mUser = (User) getArguments().getSerializable(ARG_PARAM_User);
        }

    }

    FragmentProfileBinding binding;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentProfileBinding.inflate(inflater, container, false);
        return binding.getRoot();

    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        binding.textViewNameValue.setText(mUser.getName());
        binding.textViewEmailValue.setText(mUser.getEmail());
        binding.textViewRoleValue.setText(mUser.getRole());

        binding.buttonUpdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                User user = (mUser);
                pListener.goToUpdate(user);
            }
        });
    }

    public void updateUser(User user) {
        this.mUser = user;
        if (binding != null) {
            binding.textViewNameValue.setText(user.getName());
            binding.textViewEmailValue.setText(user.getEmail());
            binding.textViewRoleValue.setText(user.getRole());
        }
    }
    ProfileFragmentListener pListener;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        pListener = (ProfileFragmentListener) context;
    }


    interface ProfileFragmentListener{
        void goToUpdate(User user);
    }




}