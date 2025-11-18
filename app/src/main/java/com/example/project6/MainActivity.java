package com.example.project6;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button; // Pastikan import ini ada
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPhone;
    Spinner spinnerType;
    Button btnAlert;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etPhone = findViewById(R.id.etPhone);
        spinnerType = findViewById(R.id.spinnerType);
        btnAlert = findViewById(R.id.btnAlert);

        String[] tipeTelepon = {"Rumah", "Kantor", "Sekolah", "Ponsel", "Lainnya"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, tipeTelepon);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerType.setAdapter(adapter);
        btnAlert.setOnClickListener(v -> tampilkanDialogKonfirmasi());
    }

    private void tampilkanDialogKonfirmasi() {
        String noTelp = etPhone.getText().toString().trim();
        String jenis = spinnerType.getSelectedItem().toString();

        if (noTelp.isEmpty()) {
            Toast.makeText(this, "Harap masukkan nomor telepon.", Toast.LENGTH_LONG).show();
            return;
        }

        new AlertDialog.Builder(this)
                .setTitle("Konfirmasi Detail")
                .setMessage("Apakah nomor " + jenis + " Anda adalah " + noTelp + "?")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("Ya, Benar", (dialog, which) -> {
                    Toast.makeText(getApplicationContext(), "Terima kasih atas konfirmasinya!", Toast.LENGTH_SHORT).show();
                })
                .setNegativeButton("Tidak, Salah", (dialog, which) -> {
                    Toast.makeText(getApplicationContext(), "Mohon perbaiki data Anda.", Toast.LENGTH_SHORT).show();
                })
                .show();
    }
}
