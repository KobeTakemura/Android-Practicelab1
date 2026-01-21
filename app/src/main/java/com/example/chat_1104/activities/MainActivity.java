package com.example.chat_1104.activities;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.chat_1104.R;

/**
 * This is the main screen shown after the user signs in.  Nothing happens here right now
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Called when the activity is first created.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Set the layout for this activity
        setContentView(R.layout.activity_main);
    }
}

