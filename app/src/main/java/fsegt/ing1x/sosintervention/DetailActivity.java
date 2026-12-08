package fsegt.ing1x.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            androidx.core.graphics.Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Recupere les informations envoyees depuis MainActivity.
        String nom = getIntent().getStringExtra(ExpertIntentContract.EXTRA_NOM);
        if (nom == null) nom = "";
        String specialite = getIntent().getStringExtra(ExpertIntentContract.EXTRA_SPECIALITE);
        if (specialite == null) specialite = "";
        double tarif = getIntent().getDoubleExtra(ExpertIntentContract.EXTRA_TARIF, 0.0);
        String telephone = getIntent().getStringExtra(ExpertIntentContract.EXTRA_TELEPHONE);
        if (telephone == null) telephone = "";
        String email = getIntent().getStringExtra(ExpertIntentContract.EXTRA_EMAIL);
        if (email == null) email = "";
        double latitude = getIntent().getDoubleExtra(ExpertIntentContract.EXTRA_LATITUDE, 0.0);
        double longitude = getIntent().getDoubleExtra(ExpertIntentContract.EXTRA_LONGITUDE, 0.0);
        boolean disponible = getIntent().getBooleanExtra(ExpertIntentContract.EXTRA_DISPONIBLE, false);
        int icone = getIntent().getIntExtra(ExpertIntentContract.EXTRA_ICONE, R.drawable.ic_key);
        int position = getIntent().getIntExtra(ExpertIntentContract.EXTRA_POSITION, 1);
        int total = getIntent().getIntExtra(ExpertIntentContract.EXTRA_TOTAL, 1);

        // Associe les vues a leurs identifiants.
        TextView tvRang = findViewById(R.id.tvRang);
        ImageView ivIcone = findViewById(R.id.ivIconeDetail);
        TextView tvNom = findViewById(R.id.tvNomDetail);
        TextView tvSpecialite = findViewById(R.id.tvSpecialiteDetail);
        TextView tvTarif = findViewById(R.id.tvTarifDetail);
        TextView tvDispo = findViewById(R.id.tvDisponibiliteDetail);
        TextView tvTelephone = findViewById(R.id.tvTelephoneDetail);
        TextView tvEmail = findViewById(R.id.tvEmailDetail);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        // Affiche les informations de l'expert.
        tvRang.setText("Intervenant n°" + position + " sur " + total);
        ivIcone.setImageResource(icone);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        String tarifTexte = (tarif == (int) tarif)
                ? String.valueOf((int) tarif)
                : String.valueOf(tarif);
        tvTarif.setText("Tarif horaire : " + tarifTexte + " DT/h");
        tvTelephone.setText("Téléphone : " + telephone);
        tvEmail.setText("Email : " + email);

        // Affiche la disponibilite en vert ou en rouge.
        if (disponible) {
            tvDispo.setText("Disponible");
            tvDispo.setTextColor(Color.parseColor("#2E7D32"));
        } else {
            tvDispo.setText("Indisponible");
            tvDispo.setTextColor(Color.RED);
        }

        // Ouvre l'application telephone avec le numero deja renseigne.
        final String finalTelephone = telephone;
        btnAppeler.setOnClickListener(v -> {
            Intent appel = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + finalTelephone));
            lancerIntent(appel, "Impossible de passer un appel : aucune application disponible");
        });

        // Ouvre une application de cartographie a la position de l'expert.
        final double finalLatitude = latitude;
        final double finalLongitude = longitude;
        final String finalNom = nom;
        btnLocaliser.setOnClickListener(v -> {
            String uriCarte = "geo:" + finalLatitude + "," + finalLongitude
                    + "?q=" + finalLatitude + "," + finalLongitude + "(" + Uri.encode(finalNom) + ")";
            Intent carte = new Intent(Intent.ACTION_VIEW, Uri.parse(uriCarte));
            lancerIntent(carte, "Impossible d'ouvrir la carte : aucune application de cartographie disponible");
        });

        // Prepare un email de demande de devis.
        final String finalSpecialite = specialite;
        final String finalEmail = email;
        btnDevis.setOnClickListener(v -> {
            String sujet = "Demande de devis - " + finalSpecialite;
            String corps = "Bonjour " + finalNom + ",\n\n"
                    + "Je souhaite obtenir un devis pour une intervention en tant que "
                    + finalSpecialite + ".\n\n"
                    + "Cordialement,\n"
                    + "Issef Ferjani";

            Intent mail = new Intent(Intent.ACTION_SENDTO);
            mail.setData(Uri.parse("mailto:"));
            mail.putExtra(Intent.EXTRA_EMAIL, new String[]{finalEmail});
            mail.putExtra(Intent.EXTRA_SUBJECT, sujet);
            mail.putExtra(Intent.EXTRA_TEXT, corps);
            lancerIntent(mail, "Impossible d'envoyer un email : aucune application de messagerie disponible");
        });
    }

    // Verifie qu'une application peut traiter l'intent avant de le lancer.
    private void lancerIntent(Intent action, String messageErreur) {
        if (action.resolveActivity(getPackageManager()) != null) {
            startActivity(action);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
