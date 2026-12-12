package com.example.laborator4;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ActivitateFavorite extends AppCompatActivity {

    private List<Imprimanta> listaFavorite = new ArrayList<>();
    private AdapterPersonalizat1 adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_favorite);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        citesteFavoriteDinSharedPreferences();

        ListView listView = findViewById(R.id.listaFavorite);
        adapter = new AdapterPersonalizat1(this, R.layout.adapter_personalizat_1, listaFavorite);
        listView.setAdapter(adapter);
    }

    private void citesteFavoriteDinSharedPreferences() {
        SharedPreferences sp = getSharedPreferences("sharedPref", MODE_PRIVATE);
        int count = sp.getInt("count", 0);

        for (int i = 0; i < count; i++) {
            String element = sp.getString("favrite " + i, "");

            String[] p = element.split(";");
            if (p.length == 5) {
                try {
                    String marca = p[0];
                    String model = p[1];
                    boolean estePornita = Boolean.parseBoolean(p[2]);
                    boolean areWIFI = Boolean.parseBoolean(p[3]);
                    float notaTiparire = Float.parseFloat(p[4]);

                    Imprimanta imprimanta = new Imprimanta(marca, model, estePornita, areWIFI, notaTiparire);
                    listaFavorite.add(imprimanta);
                } catch (Exception e) {
                    e.printStackTrace();
                }

            }
        }
    }
}
