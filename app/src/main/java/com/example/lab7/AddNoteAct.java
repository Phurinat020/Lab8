package com.example.lab7;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;
import java.util.concurrent.Executors;

public class AddNoteAct extends AppCompatActivity {

    Button addNoteButton;
    Button subMitButton;
    EditText title,textContent;
    TextView display;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        addNoteButton = findViewById(R.id.button7); //event source
        addNoteButton.setOnClickListener(new View.OnClickListener() {  //event listener
            @Override
            public void onClick(View view) {  //event handler
                //do some thing : change to "about me "page
                System.out.println("Clickkkkkkkk");
                Intent aboutMeAct = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(aboutMeAct);


            }
        });

        subMitButton = findViewById(R.id.button6);
        title = findViewById(R.id.editTextText);
        textContent = findViewById(R.id.editTextText2);
        display = findViewById(R.id.textView4);


        subMitButton.setOnClickListener(new View.OnClickListener() {  //event listener
            @Override
            public void onClick(View view) {
                //get data from user (EditText)
                String stringOfTitle =  title.getText().toString();
                String stringOfContext = textContent.getText().toString();
                Date currentDate = new Date();

                //create data in TextNote class
                TextNote note = new TextNote();
                note.setTitle(stringOfTitle);
                note.setTextContent(stringOfContext);
                note.createdDate = currentDate;

                //show data
                display.setText(note.display());

                //OOP -> entity
                NoteEntity entity = NoteMapper.toEntity(note);

                //add data to db
                Context context = view.getContext();
                Executors.newSingleThreadExecutor().execute(() -> {
                    AppDatabase.getInstance(context).noteDao().insert(entity);


                });

            }
        });
    }
}