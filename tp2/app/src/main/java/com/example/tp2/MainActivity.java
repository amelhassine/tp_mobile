package com.example.tp2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import com.example.tp2.R;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_activity);
        TextView filiere = findViewById(R.id.txtFiliere);
        TextView matiere = findViewById(R.id.txtMatiere);
        TextView annee = findViewById(R.id.txtAnnee);

        filiere.setText("Filière : LSI");
        matiere.setText("Matière : Développement Mobile");
        annee.setText("Année Universitaire : 2025-2026");
    }
}
