package com.example.laborator4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitatePOZE extends AppCompatActivity {

    private List<ImaginiDomeniu> lista = new ArrayList<>();
    private ImageAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_poze);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        List<String> linkuriImagini = new ArrayList<>();
        linkuriImagini.add("https://lcdn.altex.ro/resize/media/catalog/product/b/1/16fa6a9aef7ffd6209d5fd9338ffa0b1/b110v_bi_00_868199ad.jpg");
        linkuriImagini.add("https://lcdn.altex.ro/resize/media/catalog/product/h/l/16fa6a9aef7ffd6209d5fd9338ffa0b1/hll1232wyj1_01_71a894d1.jpg");
        linkuriImagini.add("https://lcdn.altex.ro/resize/media/catalog/product/H/P/16fa6a9aef7ffd6209d5fd9338ffa0b1/HP_LaserJet_M110W_1.jpg");
        linkuriImagini.add("https://www.rtc.ro/Admin/Public/GetImage.ashx?width=1280&height=1280&image=%2FFiles%2FImages%2FProducts%2FLarge%2FMLTM2120.jpg");
        linkuriImagini.add("https://www.rtc.ro/Admin/Public/GetImage.ashx?width=1280&height=1280&image=%2FFiles%2FImages%2FProducts%2FLarge%2FBR820000.jpg");

        List<Bitmap> imagini = new ArrayList<>();

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.myLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImagini) {
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (MalformedURLException e) {
                        throw new RuntimeException(e);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }

                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        if (imagini.size() > 0) lista.add(new ImaginiDomeniu("Xerox B110V", imagini.get(0), "https://altex.ro/imprimanta-laser-monocrom-xerox-b110v-bi-a4-usb-wi-fi/cpd/IPMB110V_BI/"));
                        if (imagini.size() > 1) lista.add(new ImaginiDomeniu("Brother HL-L1232", imagini.get(1), "https://altex.ro/imprimanta-laser-monocrom-brother-hl-l1232wyj1-a4-wi-fi-alb-negru/cpd/IPMHLL1232WYJ1/"));
                        if (imagini.size() > 2) lista.add(new ImaginiDomeniu("HP LaserJet M110", imagini.get(2), "https://altex.ro/imprimanta-laser-monocrom-hp-laserjet-m110w-7md66f-a4-usb-wi-fi-alb-gri/cpd/IPM7MD66F/"));
                        if (imagini.size() > 3) lista.add(new ImaginiDomeniu("Samsung MLT-M2120", imagini.get(3), "https://altex.ro/imprimante/cpl/"));
                        if (imagini.size() > 4) lista.add(new ImaginiDomeniu("Brother HL-L2350DW", imagini.get(4), "https://altex.ro/imprimante/cpl/"));

                        ListView lv = findViewById(R.id.Imagini);
                        adapter = new ImageAdapter(getApplicationContext(), R.layout.imagine_layout, lista);
                        lv.setAdapter(adapter);

                        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                            @Override
                            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                                Intent it = new Intent(getApplicationContext(), ActivitateWebView.class);
                                it.putExtra("link", lista.get(i).getLink());
                                startActivity(it);
                            }
                        });
                    }
                });
            }
        });
    }
}
