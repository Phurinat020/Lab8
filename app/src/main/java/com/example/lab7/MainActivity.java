package com.example.lab7;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button aboutMeButton, addNoteButton, displayNoteButton;
    ImageView logo;
    ProgressBar progressBar;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        aboutMeButton = findViewById(R.id.button4); //event source
        logo = findViewById(R.id.imageView);
        logo.setImageResource(R.drawable.note);


        aboutMeButton.setOnClickListener(new View.OnClickListener() {  //event listener
            @Override
            public void onClick(View view) {  //event handler
                //do some thing : change to "about me "page
                System.out.println("Clickkkkkkkk");
                Intent aboutMeAct = new Intent(getApplicationContext(), AboutMeActivity.class);
                startActivity(aboutMeAct);

            }
        });
        addNoteButton = findViewById(R.id.button); //event source
        addNoteButton.setOnClickListener(new View.OnClickListener() {  //event listener
            @Override
            public void onClick(View view) {  //event handler
                //do some thing : change to "about me "page
                System.out.println("Clickkkkkkkk");
                Intent aboutMeAct = new Intent(getApplicationContext(), AddNoteAct.class);
                startActivity(aboutMeAct);

            }
        });

        progressBar = findViewById(R.id.progressBar);
        progressBar.setVisibility(View.GONE);

        displayNoteButton = findViewById(R.id.button3);
        displayNoteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //1.show progress bar
                progressBar.setVisibility(View.VISIBLE);
                //2.create thread
                new Thread(() -> {
                    //2.1 delay/sleep 2 second
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    //2.2 load data from database
                    //2.3 back to main thread
                    runOnUiThread(() -> {
                        //2.4 remove progress bar
                        progressBar.setVisibility(View.GONE);
                        //2.5 go to Add Note Activity
                        System.out.println("Clickkkkkkkk");
                        Intent displayNoteAct = new Intent(getApplicationContext(), DisplayActivity.class);
                        startActivity(displayNoteAct);

                    });
                }).start();

            }
        });
    }
}