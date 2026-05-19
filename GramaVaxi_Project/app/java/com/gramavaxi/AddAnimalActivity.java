package com.gramavaxi;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class AddAnimalActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_animal);

        EditText name = findViewById(R.id.name);
        EditText breed = findViewById(R.id.breed);
        EditText age = findViewById(R.id.age);
        Button save = findViewById(R.id.saveBtn);

        DatabaseHelper db = new DatabaseHelper(this);

        save.setOnClickListener(v -> {
            db.insertAnimal(name.getText().toString(), breed.getText().toString(), age.getText().toString());
            Toast.makeText(this, "Saved!", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
