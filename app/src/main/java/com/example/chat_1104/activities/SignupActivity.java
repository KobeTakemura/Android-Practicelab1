package com.example.chat_1104.activities;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.chat_1104.databinding.ActivitySignupBinding;
import com.example.chat_1104.utilities.Constants;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import java.util.HashMap;
import java.util.Map;

/**
 * This activity allows users to create a new account (sign up).
 */
public class SignupActivity extends AppCompatActivity {

    //View binding for accessing UI elements
    private ActivitySignupBinding binding;

    //Firebase authentication instance
    private FirebaseAuth auth;

    //Firebase Firestore database instance
    private FirebaseFirestore db;

    /**
     * Called when the activity is first created.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        //Set up view binding
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        //Initialize Firebase services
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        //Set click listener for signup button
        binding.buttonSignup.setOnClickListener(v -> signUp());

        //Set click listener to go to sign-in screen
        binding.textSignIn.setOnClickListener(v ->
                startActivity(new Intent(this, SignInActivity.class))
        );
    }

    /**
     * Registers a new user with email and password, and stores user data in Firestore.
     */
    private void signUp() {
        String firstName = binding.inputName.getText().toString().trim();
        String lastName = binding.inputLastName.getText().toString().trim();
        String email = binding.inputEmail.getText().toString().trim();
        String password = binding.inputConfirmPassword.getText().toString().trim();
        //Check if all fields are filled, toast message if not
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            showToast("All fields required");
            return;
        }

        //Create a new user with Firebase Authentication
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {
                    if (!task.isSuccessful()) {
                        // Show error message if sign-up fails
                        showToast(task.getException() != null && task.getException().getMessage() != null
                                ? task.getException().getMessage()
                                : "Sign up failed");
                        return;
                    }

                    //Get the user ID of newly created user
                    String uid = auth.getCurrentUser() != null ? auth.getCurrentUser().getUid() : null;
                    if (uid == null) {
                        showToast("Sign up failed");
                        return;
                    }

                    //Prepare user data to store in Firestore
                    Map<String, Object> user = new HashMap<>();
                    user.put(Constants.KEY_FIRST_NAME, firstName);
                    user.put(Constants.KEY_LAST_NAME, lastName);
                    user.put(Constants.KEY_EMAIL, email);
                    user.put(Constants.KEY_IMAGE, null);

                    //Save user data in Firestore under the user's UID
                    db.collection(Constants.KEY_COLLECTION_USERS)
                            .document(uid)
                            .set(user)
                            .addOnSuccessListener(unused -> {
                                // Go to main screen on success
                                startActivity(new Intent(this, MainActivity.class));
                                finish();
                            })
                            .addOnFailureListener(e -> showToast(
                                    e != null && e.getMessage() != null ? e.getMessage() : "Firestore write failed"
                            ));
                });
    }

    /**
     * Shows a short popup message.
     */
    private void showToast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}



