package fsegt.ing1x.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

// Ecran principal : liste des experts.
public class sMainActivity extends AppCompatActivity {

    private ArrayList<Expert> tousLesExperts;
    private ExpertAdapter adapter;
    private ListView listView;
    private CheckBox cbDisponibles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Evite que le contenu soit cache sous la barre d'etat.
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Recupere les composants de l'ecran.
        listView = findViewById(R.id.listViewExperts);
        cbDisponibles = findViewById(R.id.cbDisponibles);

        // Charge les 12 experts en memoire.
        tousLesExperts = ExpertData.getExperts();
        adapter = new ExpertAdapter(this, new ArrayList<>(tousLesExperts));
        listView.setAdapter(adapter);

        // Filtre la liste lorsque la case est cochee ou decochee.
        cbDisponibles.setOnCheckedChangeListener((buttonView, estCoche) -> {
            ArrayList<Expert> liste = new ArrayList<>();
            if (estCoche) {
                for (Expert expert : tousLesExperts) {
                    if (expert.isEstDisponible()) {
                        liste.add(expert);
                    }
                }
            } else {
                liste.addAll(tousLesExperts);
            }
            adapter.mettreAJour(liste);
        });

        // Ouvre DetailActivity lorsque l'utilisateur selectionne un expert.
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Expert expert = adapter.getItem(position);
            if (expert == null) {
                return;
            }

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(ExpertIntentContract.EXTRA_NOM, expert.getNom());
            intent.putExtra(ExpertIntentContract.EXTRA_SPECIALITE, expert.getSpecialite());
            intent.putExtra(ExpertIntentContract.EXTRA_TARIF, expert.getTarifHoraire());
            intent.putExtra(ExpertIntentContract.EXTRA_TELEPHONE, expert.getTelephone());
            intent.putExtra(ExpertIntentContract.EXTRA_EMAIL, expert.getEmail());
            intent.putExtra(ExpertIntentContract.EXTRA_LATITUDE, expert.getLatitude());
            intent.putExtra(ExpertIntentContract.EXTRA_LONGITUDE, expert.getLongitude());
            intent.putExtra(ExpertIntentContract.EXTRA_DISPONIBLE, expert.isEstDisponible());
            intent.putExtra(ExpertIntentContract.EXTRA_ICONE, expert.getIconeResId());

            // Position dans la liste actuellement affichee.
            intent.putExtra(ExpertIntentContract.EXTRA_POSITION, position + 1);
            intent.putExtra(ExpertIntentContract.EXTRA_TOTAL, adapter.getCount());

            startActivity(intent);
        });
    }
}
