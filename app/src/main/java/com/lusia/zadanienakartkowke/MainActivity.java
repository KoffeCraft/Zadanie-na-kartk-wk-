package com.lusia.zadanienakartkowke;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    Spinner spinner;
    //RadioButton radioButtonRos, radioButtonWsz, radioButtonMies;
    TextView textViewLiczba;
    SeekBar seekBar;
    CheckBox checkBox;
    EditText editTextWaga, editTextGatunek;
    Button buttonDodaj;
    ListView listView;

    ArrayList<String> listaRyb = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        spinner = findViewById(R.id.spinner);
        //radioButtonRos = findViewById(R.id.radioButtonRos);
        //radioButtonWsz = findViewById(R.id.radioButtonWsz);
        //radioButtonMies = findViewById(R.id.radioButtonMies);
        textViewLiczba = findViewById(R.id.textViewLiczba);
        seekBar = findViewById(R.id.seekBar);
        checkBox = findViewById(R.id.checkBox);
        editTextWaga = findViewById(R.id.editTextWaga);
        editTextGatunek = findViewById(R.id.editTextGatunek);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapterListy = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaRyb);
        listView.setAdapter(adapterListy);

        buttonDodaj.setOnClickListener(view -> {
            String sposob = spinner.getSelectedItem().toString();
            String wybrana = String.valueOf(editTextGatunek.getText());
            int waga = Integer.parseInt(String.valueOf(editTextWaga.getText()));
            boolean okresOchronny = checkBox.isChecked();
            int dlugosc = seekBar.getProgress();

            //String typRyby;
            /*if(radioButtonRos.isChecked()){
                typRyby = "roślinożerna";
            } else if (radioButtonWsz.isChecked()) {
                typRyby = "wszystkożerna";
            }else {
                typRyby = "mięsożerna";
            }*/

            String chroniona;
            if(okresOchronny){
                chroniona = "Tak";
            }else {
                chroniona = "Nie";
            }

            listaRyb.add("Gatunek: "+wybrana+" | Spsób odżywiania: "+sposob+" | Długość: "+dlugosc+" | Czy chroniona: "+chroniona
            + " | Waga: "+waga);
            adapterListy.notifyDataSetChanged();
        });

        seekBar.setProgress(1);
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
                textViewLiczba.setText(""+i);
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {

            }

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {

            }
        });
    }
}