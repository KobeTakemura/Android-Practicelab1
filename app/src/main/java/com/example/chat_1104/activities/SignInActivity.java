package com.example.chat_1104.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.chat_1104.databinding.ActivitySignInBinding;
import com.google.firebase.auth.FirebaseAuth;

/**
 * This activity handles the sign-in screen for users.
 */
public class SignInActivity extends AppCompatActivity {
    //View binding for accessing UI elements
    private ActivitySignInBinding binding;
    //Firebase authentication instance
    private FirebaseAuth auth;
    /**
     * Called when the activity is first created.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Set up view binding
        binding = ActivitySignInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Initialize Firebase authentication
        auth = FirebaseAuth.getInstance();

        //Set up button click listeners
        setListeners();
    }

    /**
     * Sets click listeners for buttons on the sign-in screen.
     */
    private void setListeners() {
        //Sign in button click
        binding.buttonSignIn.setOnClickListener(v -> signIn());

        //Create account text click
        binding.textCreateNewAccount.setOnClickListener(v ->
                startActivity(new Intent(this, SignupActivity.class))
        );
    }

    /**
     * Signs in the user with the entered email and password.
     * Shows messages on success or failure.
     */
    private void signIn() {
        String email = binding.inputEmail.getText().toString().trim();
        String password = binding.inputPassword.getText().toString().trim();

        //Check for empty input fields
        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        //Try to sign in with Firebase Authentication
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        //Sign-in success
                        Toast.makeText(this, "Login successful", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(this, MainActivity.class));
                        finish();
                    } else {
                        //Sign-in failed
                        Toast.makeText(this, "Unable to sign in", Toast.LENGTH_SHORT).show();
                    }
                });
    }
}




