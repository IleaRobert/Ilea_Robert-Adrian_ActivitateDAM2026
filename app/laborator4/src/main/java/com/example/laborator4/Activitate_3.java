package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class Activitate_3 extends AppCompatActivity {

    private List<Imprimanta> lista = new ArrayList<>();
    private AdapterPersonalizat1 adapter = null;
    private int idModificat = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Intent it = getIntent();
        if (it != null && it.hasExtra("limp")) {
            List<Imprimanta> listaPrimita = (ArrayList<Imprimanta>) it.getSerializableExtra("limp");
            if (listaPrimita != null) {
                lista = listaPrimita;
            }
        }

        ListView listView = findViewById(R.id.lista3);
        adapter = new AdapterPersonalizat1(this, R.layout.adapter_personalizat_1, lista);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((adapterView, view, i, l) -> {
            Intent intentModifica = new Intent(getApplicationContext(), Adauga_Imprimanta.class);
            intentModifica.putExtra("imprimanta", lista.get(i));
            idModificat = i;
            startActivityForResult(intentModifica, 209);
            Toast.makeText(getApplicationContext(), lista.get(i).toString(), Toast.LENGTH_SHORT).show();
        });

        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            lista.remove(position);
            adapter.notifyDataSetChanged();
            return true;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK && requestCode == 209 && data != null) {
            Imprimanta imprimantaModificata = (Imprimanta) data.getSerializableExtra("imprimanta");
            if (imprimantaModificata == null && data.getExtras() != null) {
                Bundle b = data.getExtras();
                String marca = b.getString("marca");
                String model = b.getString("model");
                boolean estePornita = b.getBoolean("estePornita");
                boolean areWIFI = b.getBoolean("areWIFI");
                float notaTiparire = b.getFloat("notaTiparire");
                imprimantaModificata = new Imprimanta(marca, model, estePornita, areWIFI, notaTiparire);
            }

            if (imprimantaModificata != null && idModificat != -1 && idModificat < lista.size()) {
                lista.set(idModificat, imprimantaModificata);
                adapter.notifyDataSetChanged();
            }
        }
    }
}
