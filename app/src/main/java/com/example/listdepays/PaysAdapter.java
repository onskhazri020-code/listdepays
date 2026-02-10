package com.example.listdepays;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import java.util.List;

public class PaysAdapter extends ArrayAdapter<Pays> {
    private Context context;
    private List<Pays> listePays;

    public PaysAdapter(@NonNull Context context, List<Pays> objects) {
        super(context, 0, objects);
        this.context = context;
        this.listePays = objects;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_pays, parent, false);

            holder = new ViewHolder();
            holder.nomPays = convertView.findViewById(R.id.nom_pays);
            holder.population = convertView.findViewById(R.id.textView_population);
            holder.drapeau = convertView.findViewById(R.id.imageView_flag);

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Pays pays = listePays.get(position);
        holder.nomPays.setText(pays.getNom());
        holder.population.setText("Population: " + pays.getPopulation() + " millions");
        holder.drapeau.setImageResource(pays.getImage());

        return convertView;
    }

    static class ViewHolder {
        TextView nomPays;
        TextView population;
        ImageView drapeau;
    }
}