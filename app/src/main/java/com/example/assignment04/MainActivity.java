package com.example.assignment04;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements WelcomeFragment.MainFragmentListener, CreateUserFragment.CreateUserFragmentListener, ProfileFragment.ProfileFragmentListener, UpdateProfileFragment.UpdateProfileFragmentListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.rootLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        getSupportFragmentManager().beginTransaction()
                .add(R.id.rootLayout, new WelcomeFragment())
                .commit();
    }

    @Override
    public void goToRegistration() {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.rootLayout, new CreateUserFragment())
                .addToBackStack(null)
                .commit();
    }


    @Override
    public void goToProfile(User user) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.rootLayout, ProfileFragment.newInstance(user), "Profile")
                .addToBackStack(null)
                .commit();
    }

    @Override
    public void sendUpdatedUser(User user) {

        ProfileFragment profileFragment = (ProfileFragment)
                getSupportFragmentManager().findFragmentByTag("Profile");

        if (profileFragment != null) {

            profileFragment.updateUser(user);
        }

        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void cancelUpdate() {
        getSupportFragmentManager().popBackStack();
    }

    @Override
    public void goToUpdate(User user) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.rootLayout, UpdateProfileFragment.newInstance(user))
                .addToBackStack(null)
                .commit();
    }
}