package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Switch;

import androidx.room.Room;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

public class Adauga_Imprimanta extends AppCompatActivity {

    private EditText etmarca;
    private EditText etmodel;
    private Switch sw;
    private CheckBox cb;
    private RatingBar rb;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adauga_imprimanta);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }


    public void culegeDate(View view) {

        EditText etmarca = findViewById(R.id.textMarca);
        EditText etmodel = findViewById(R.id.textModel);
        Switch sw = findViewById(R.id.switch1);
        CheckBox cb =findViewById(R.id.checkBox);
        RatingBar rb = findViewById(R.id.ratingBar);

        String marca = etmarca.getText().toString();
        String model = etmodel.getText().toString();
        Boolean estePornita = sw.isChecked();
        Boolean areWIFI = cb.isChecked();
        Float notaTiparire = rb.getRating();

        Imprimanta imprimanta = new Imprimanta(marca, model, estePornita, areWIFI, notaTiparire);

        salveazaInFisier(imprimanta);

        ImprimantaDatabase database = Room.databaseBuilder(this, ImprimantaDatabase.class, "ImprimantaDatabase").allowMainThreadQueries().build();

        database.imprimantaDAO().insertImprimanta(imprimanta);


        Bundle bundle = new Bundle();
        bundle.putString("marca", marca);
        bundle.putString("model", model);
        bundle.putBoolean("estePornita", estePornita);
        bundle.putBoolean("areWIFI", areWIFI);
        bundle.putFloat("notaTiparire", notaTiparire);


        Intent it = new Intent();
        it.putExtras(bundle);

        setResult(RESULT_OK, it);
        finish();

    }

    private void salveazaInFisier(Imprimanta imprimanta) {
        try {
            FileOutputStream fos = openFileOutput("imprimante.txt", MODE_APPEND);
            OutputStreamWriter writer = new OutputStreamWriter(fos);
            String linie = imprimanta.getMarca() + ";" +
                    imprimanta.getModel() + ";" +
                    imprimanta.isEstePornita() + ";" +
                    imprimanta.isAreWIFI() + ";" +
                    imprimanta.getNotaTiparire() + "\n";
            writer.write(linie);
            writer.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}