package com.example.modul1project;

import android.os.Bundle;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.view.View;
import android.widget.*;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private EditText ekode, eNama, eTelp;
    private Button bBaru, bSimpan, bUbah, bHapus;
    private TableLayout tabelData;

    private DatabaseManager dm;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dm = new DatabaseManager(this);

        ekode = findViewById(R.id.edTextKode);
        eNama = findViewById(R.id.edTextNama);
        eTelp = findViewById(R.id.edTextPhone);

        bBaru = findViewById(R.id.btnBaru);
        bSimpan = findViewById(R.id.btnSimpan);
        bUbah = findViewById(R.id.btnUbah);
        bHapus = findViewById(R.id.btnHapus);

        tabelData = findViewById(R.id.table_data);

        bSimpan.setOnClickListener(v -> simpanData());
        bUbah.setOnClickListener(v -> ubahData());
        bHapus.setOnClickListener(v -> hapusData());
        bBaru.setOnClickListener(v -> kosongkanField());

        updateTable();
    }

    private void simpanData() {
        try {
            int id = Integer.parseInt(ekode.getText().toString());
            dm.addRow(id, eNama.getText().toString(), eTelp.getText().toString());

            Toast.makeText(this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
            updateTable();
            kosongkanField();

        } catch (Exception e) {
            Toast.makeText(this, "Gagal simpan", Toast.LENGTH_LONG).show();
        }
    }

    private void ubahData() {
        try {
            int id = Integer.parseInt(ekode.getText().toString());
            dm.updateRow(id, eNama.getText().toString(), eTelp.getText().toString());

            Toast.makeText(this, "Data berhasil diubah", Toast.LENGTH_SHORT).show();
            updateTable();
            kosongkanField();

        } catch (Exception e) {
            Toast.makeText(this, "Gagal ubah", Toast.LENGTH_LONG).show();
        }
    }

    private void hapusData() {
        try {
            int id = Integer.parseInt(ekode.getText().toString());
            dm.deleteRow(id);

            Toast.makeText(this, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
            updateTable();
            kosongkanField();

        } catch (Exception e) {
            Toast.makeText(this, "Gagal hapus", Toast.LENGTH_LONG).show();
        }
    }

    private void kosongkanField() {
        ekode.setText("");
        eNama.setText("");
        eTelp.setText("");
    }

    private void updateTable() {

        while (tabelData.getChildCount() > 1) {
            tabelData.removeViewAt(1);
        }

        ArrayList<ArrayList<Object>> data = dm.getAllData();

        for (ArrayList<Object> row : data) {

            TableRow tableRow = new TableRow(this);

            TextView idTxt = new TextView(this);
            idTxt.setText("  " + row.get(0).toString() + "  ");
            idTxt.setPadding(20, 10, 20, 10);
            tableRow.addView(idTxt);

            TextView namaTxt = new TextView(this);
            namaTxt.setText("  " + row.get(1).toString() + "  ");
            namaTxt.setPadding(20, 10, 20, 10);
            tableRow.addView(namaTxt);

            TextView telpTxt = new TextView(this);
            telpTxt.setText("  " + row.get(2).toString() + "  ");
            telpTxt.setPadding(20, 10, 20, 10);
            tableRow.addView(telpTxt);

            tabelData.addView(tableRow);
        }
    }
}