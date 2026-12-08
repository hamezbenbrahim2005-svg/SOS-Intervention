package fsegt.ing1x.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

// Adapter de la liste des experts.
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private int couleurParDefaut = Color.BLACK;
    private boolean couleurInitialisee = false;

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, new ArrayList<>(experts));
    }

    // Construit ou reutilise une ligne de la liste.
    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View vue = convertView;
        if (vue == null) {
            vue = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        TextView tvTarif = vue.findViewById(R.id.tvTarif);
        if (!couleurInitialisee) {
            couleurParDefaut = tvTarif.getCurrentTextColor();
            couleurInitialisee = true;
        }

        Expert expert = getItem(position);
        if (expert == null) {
            return vue;
        }

        ImageView ivIcon = vue.findViewById(R.id.ivIcon);
        TextView tvNom = vue.findViewById(R.id.tvNom);
        TextView tvSpecialite = vue.findViewById(R.id.tvSpecialite);
        View vDispo = vue.findViewById(R.id.vDispo);

        ivIcon.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());

        // Affiche le tarif sans decimales lorsqu'il s'agit d'un nombre entier.
        double tarif = expert.getTarifHoraire();
        String tarifTexte = (tarif == (int) tarif)
                ? String.valueOf((int) tarif)
                : String.valueOf(tarif);
        tvTarif.setText(tarifTexte + " DT/h");

        // Point de disponibilite : vert si disponible, rouge sinon.
        if (expert.isEstDisponible()) {
            vDispo.setBackgroundResource(R.drawable.dot_green);
        } else {
            vDispo.setBackgroundResource(R.drawable.dot_red);
        }

        // Regle speciale : indisponible et tarif strictement superieur a 50.
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            vue.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // Reinitialise le style pour eviter les effets du recyclage des lignes.
            vue.setBackgroundColor(Color.TRANSPARENT);
            tvTarif.setTextColor(couleurParDefaut);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return vue;
    }

    // Met a jour le contenu sans recreer l'adapter.
    public void mettreAJour(List<Expert> nouvelleListe) {
        clear();
        addAll(nouvelleListe);
        notifyDataSetChanged();
    }
}
