package fr.iutlille.ctp2024;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        setTitle("Super Taches");
        TacheApplication activity = (TacheApplication) getApplicationContext();
        Intent intent = new Intent(this, TacheActivity.class);

        Button btn_quitter = (Button) findViewById(R.id.btn_quitter);
        btn_quitter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
                System.exit(0);
            }
        });

        Button btn_mesTaches = (Button) findViewById(R.id.btn_mestaches);
        btn_mesTaches.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(intent);
            }
        });




        updateCpts(activity.cpt_taches,activity.cpt_urgents);
    }

    public void updateCpts(int newValueAFaire, int newValueUrgent){
        TextView cpt_afaire = (TextView) findViewById(R.id.cpt_afaire);
        cpt_afaire.setText(""+newValueAFaire);
        TextView cpt_urgent = (TextView) findViewById(R.id.cpt_urgent);
        cpt_urgent.setText(""+newValueUrgent);
    }
}