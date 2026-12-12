package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import android.widget.Toast;
import androidx.room.Room;

public class MainActivity extends AppCompatActivity {
    private static ImprimantaDatabase database;





    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        
        database = Room.databaseBuilder(
                this,
                ImprimantaDatabase.class,
                "ImprimantaDatabase"
        ).allowMainThreadQueries().build();
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button btnDeschideActivitate3 = findViewById(R.id.DeschidereActivitate3);
        btnDeschideActivitate3.setOnClickListener(v -> {

            Intent it = new Intent(this, Activitate_3.class);
            it.putExtra("limp", listaImprimante);
            startActivity(it);


        });

        Button btnPOZE = findViewById(R.id.button_POZE);
        btnPOZE.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent it = new Intent(MainActivity.this, ActivitatePOZE.class);
                startActivity(it);
            }
        });


    }

    public void selectMethod(View view) {
        List<Imprimanta> imprimante = database.imprimantaDAO().getAllImprimante();
        Toast.makeText(this, imprimante.toString(), Toast.LENGTH_SHORT).show();
    }

    public void insertMethod(View view) {
        Imprimanta imprimanta = new Imprimanta("HP", "LaserJet", true, true, 9.5f);
        database.imprimantaDAO().insertImprimanta(imprimanta);
    }

    public void deschideActivitateAdaugare(View view) {

        Intent it = new Intent(this, Adauga_Imprimanta.class);
        startActivityForResult(it, 10);


    }

    public void deschideActivitateAdaugareAI(View view) {
        Intent it = new Intent(this, Adauga_Imprimanta_AI.class);
        startActivityForResult(it, 20);
    }

    public void deschideActivitateFavorite(View view) {
        Intent it = new Intent(this, ActivitateFavorite.class);
        startActivity(it);
    }


    ArrayList<Imprimanta> listaImprimante = new ArrayList<>();


    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if ((requestCode == 10 || requestCode == 20) && resultCode == RESULT_OK && data != null) {

            Bundle bundle = data.getExtras();

            if (bundle != null) {
                String marca = bundle.getString("marca");
                String model = bundle.getString("model");
                boolean estePornita = bundle.getBoolean("estePornita");
                boolean areWIFI = bundle.getBoolean("areWIFI");
                float notaTiparire = bundle.getFloat("notaTiparire");

                Imprimanta imprimanta = new Imprimanta(marca, model, estePornita, areWIFI, notaTiparire);

                if (imprimanta != null) {
                    listaImprimante.add(imprimanta);
                }


            }

        }
    }
}