package com.heryswiat.listview_lhha;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class Adaptador extends BaseAdapter {
    Context context;
    LayoutInflater inflater;
    String datos[][];

    public Adaptador(Context context, String[][] datos) {
        this.context = context;
        this.datos = datos;
        inflater=(LayoutInflater)context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
    }


    @Override
    public int getCount() {
        return datos.length;
    }

    @Override
    public Object getItem(int i) {
        return null;
    }

    @Override
    public long getItemId(int i) {
        return 0;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewGroup) {
        final View vista = inflater.inflate(R.layout.layout_diseno, null);

        TextView nombre = vista.findViewById(R.id.textView2);
        TextView nivel = vista.findViewById(R.id.textView3);
        ImageView imagen = vista.findViewById(R.id.imageView);

        imagen.setImageResource(Integer.valueOf(datos[i][0]));
        nombre.setText(datos[i][1]);
        nivel.setText(datos[i][2]);

        return vista;
    }
}
