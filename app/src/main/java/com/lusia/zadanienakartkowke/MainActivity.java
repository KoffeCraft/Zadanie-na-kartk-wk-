package com.lusia.zadanienakartkowke;

import android.os.Bundle;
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

public class MainActivity extends AppCompatActivity {
    Spinner spinner;
    RadioButton radioButtonRos, radioButtonWsz, radioButtonMies;
    TextView textViewLiczba;
    SeekBar seekBar;
    CheckBox checkBox;
    EditText editTextWaga;
    Button buttonDodaj;
    ListView listView;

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
        radioButtonRos = findViewById(R.id.radioButtonRos);
        radioButtonWsz = findViewById(R.id.radioButtonWsz);
        radioButtonMies = findViewById(R.id.radioButtonMies);
        textViewLiczba = findViewById(R.id.textViewLiczba);
        seekBar = findViewById(R.id.seekBar);
        checkBox = findViewById(R.id.checkBox);
        editTextWaga = findViewById(R.id.editTextWaga);
        buttonDodaj = findViewById(R.id.buttonDodaj);
        listView = findViewById(R.id.listView);
    }
}