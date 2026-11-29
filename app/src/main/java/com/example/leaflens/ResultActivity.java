
package com.example.leaflens;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView txtPlantName = findViewById(R.id.txtPlantName);
        TextView txtScientificName = findViewById(R.id.txtScientificName);
        TextView txtClimate = findViewById(R.id.txtClimate);
        TextView txtFunFact = findViewById(R.id.txtFunFact);
        ImageView imgPlant = findViewById(R.id.imgPlant);
        Button btnBack = findViewById(R.id.btnBack);

        // Receive the recognized plant name
        String plantName = getIntent().getStringExtra("plantName");

        // Search the local plant dataset
        String[] plant = null;

        if (plantName != null) {
            plant = PlantData.search(plantName);
        }

        // Display plant information
        if (plant != null) {
            txtPlantName.setText(plant[0]);
            txtScientificName.setText("Scientific Name: " + plant[1]);
            txtClimate.setText("Climate: " + plant[2]);
            txtFunFact.setText("Fun Fact: " + plant[3]);
            imgPlant.setImageBitmap(PlantImage.generate(plant[0]));
            imgPlant.setVisibility(View.VISIBLE);

        } else {
            txtPlantName.setText("Plant Not Found");
            txtScientificName.setText("");
            txtClimate.setText("");
            txtFunFact.setText(
                    "Try another plant, such as rose, sunflower or lavender.");
            imgPlant.setVisibility(View.GONE);
        }


        // Return to home screen
        btnBack.setOnClickListener(v -> finish());
    }
}
