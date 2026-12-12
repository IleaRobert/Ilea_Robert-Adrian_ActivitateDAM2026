package com.example.laborator4;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.room.Room;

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
                lista.addAll(listaPrimita);
        }

        ImprimantaDatabase database = Room.databaseBuilder(this, ImprimantaDatabase.class, "ImprimantaDatabase").allowMainThreadQueries().build();

        List<Imprimanta> listaDinBD = database.imprimantaDAO().getAllImprimante();
        lista.addAll(listaDinBD);

        EditText etCautaMarca = findViewById(R.id.etCautaMarca);
        Button btnCautaMarca = findViewById(R.id.btnCautaMarca);

        btnCautaMarca.setOnClickListener(v -> {
            String marcaCautata = etCautaMarca.getText().toString();
            Imprimanta imprimantaGasita = database.imprimantaDAO().getImprimantaByMarca(marcaCautata);

            if (imprimantaGasita != null) {
                Toast.makeText(this, imprimantaGasita.toString(), Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Nu exista in baza de date", Toast.LENGTH_SHORT).show();
            }
        });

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
            Imprimanta imprimantaSelectata = lista.get(position);

            SharedPreferences sp;
            sp = getSharedPreferences("sharedPref", MODE_PRIVATE);
            SharedPreferences.Editor editor = sp.edit();

            int count = sp.getInt("count", 0);
            String textObiect = imprimantaSelectata.getMarca() + ";" +
                    imprimantaSelectata.getModel() + ";" +
                    imprimantaSelectata.isEstePornita() + ";" +
                    imprimantaSelectata.isAreWIFI() + ";" +
                    imprimantaSelectata.getNotaTiparire();

            editor.putString("favorite_" + count, textObiect);
            editor.putInt("count", count + 1);
            editor.commit();

            Toast.makeText(getApplicationContext(), "Salvat la favorite: " + imprimantaSelectata.getMarca(), Toast.LENGTH_SHORT).show();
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
                
                Imprimanta imprimantaVeche = lista.get(idModificat);
                imprimantaModificata = new Imprimanta(marca, model, estePornita, areWIFI, notaTiparire);
                imprimantaModificata.setId(imprimantaVeche.getId());
            }

            if (imprimantaModificata != null && idModificat != -1 && idModificat < lista.size()) {
                lista.set(idModificat, imprimantaModificata);
                adapter.notifyDataSetChanged();
                
                if (imprimantaModificata.getId() > 0) {
                    ImprimantaDatabase database = Room.databaseBuilder(this, ImprimantaDatabase.class, "ImprimantaDatabase").allowMainThreadQueries().build();
                    database.imprimantaDAO().update(imprimantaModificata);
                }
            }
        }
    }
}
