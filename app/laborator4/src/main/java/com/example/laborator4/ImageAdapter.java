package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ImageAdapter extends BaseAdapter {

    private List<ImaginiDomeniu> lista;
    private Context ctx;
    private int resursaLayout;

    public ImageAdapter(Context ctx, int resursaLayout, List<ImaginiDomeniu> lista) {
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
        this.lista = lista;
    }

    @Override
    public int getCount() {
        if (lista == null) {
            return 0;
        }
        return lista.size();
    }

    @Override
    public Object getItem(int position) {
        if (lista == null || position < 0 || position >= lista.size()) {
            return null;
        }
        return lista.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View v = convertView;
        if (v == null) {
            LayoutInflater inflater = LayoutInflater.from(ctx);
            v = inflater.inflate(resursaLayout, parent, false);
        }

        ImageView imagineIV = v.findViewById(R.id.imagineIV);
        TextView textAfisatTV = v.findViewById(R.id.textAfisatTV);

        ImaginiDomeniu item = (ImaginiDomeniu) getItem(position);

        if (item != null) {
            if (imagineIV != null && item.getImagine() != null) {
                imagineIV.setImageBitmap(item.getImagine());
            }
            if (textAfisatTV != null) {
                textAfisatTV.setText(item.getTextAfisat());
            }
        }

        return v;
    }
}
