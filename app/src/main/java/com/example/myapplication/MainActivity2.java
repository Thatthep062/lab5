package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {
    Button SubmitButton;

    EditText title,textConTent;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });
        SubmitButton = findViewById(R.id.button2);
        title = findViewById(R.id.editTextText);
        textConTent = findViewById(R.id.editTextText2);
        display = findViewBtId(R.id.textView);

        submitButton.setOnClikkListener(new View.OnClickListener() {
            @Override
            public void onClick (View view) {

                String stringoftitle =  title.getText().toString();
                String stringofContent = textConTent.getText().toString();
                Date currentDate = new Date();

                //create data in TextNote class
                TextNote note = new TextNote();
                note.setTitle(stringoftitle);
                note.createdDate = currentDate;

                display.setText(note.display());

            }
}