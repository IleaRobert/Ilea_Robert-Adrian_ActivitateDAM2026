package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.List;

public class AdapterPersonalizat1 extends BaseAdapter {

    private List<Imprimanta> listaImprimante;
    private Context ctx;
    private int resursaLayout;

    public AdapterPersonalizat1(Context ctx, int resursaLayout, List<Imprimanta> listaImprimante) {
        this.ctx = ctx;
        this.resursaLayout = resursaLayout;
        this.listaImprimante = listaImprimante;
    }

    @Override
    public int getCount() {
        return listaImprimante.size();
    }

    @Override
    public Object getItem(int position) {
        return listaImprimante.get(position);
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

        TextView textMarca = v.findViewById(R.id.textMarca);
        TextView textModel = v.findViewById(R.id.textModel);
        TextView textDetalii = v.findViewById(R.id.textDetalii);

        Imprimanta imprimanta = (Imprimanta) getItem(position);

        if (imprimanta != null) {
            if (textMarca != null) {
                textMarca.setText(imprimanta.toString());
            }
            if (textModel != null) {
                textModel.setVisibility(View.GONE);
            }
            if (textDetalii != null) {
                textDetalii.setVisibility(View.GONE);
            }
        }

        return v;
    }
}
