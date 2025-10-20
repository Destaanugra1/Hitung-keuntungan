package com.kalkulator.keuntunganusaha;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.NumberFormat;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText etPemasukan;
    TextView tvOperasional, tvPajak, tvTotal;
    Button btnHitung;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // biar layout gak ketimpa system bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // 🔹 Hubungkan elemen UI
        etPemasukan = findViewById(R.id.et_pemasukan);
        tvOperasional = findViewById(R.id.tv_operasional);
        tvPajak = findViewById(R.id.tv_pajak);
        tvTotal = findViewById(R.id.tv_total);
        btnHitung = findViewById(R.id.btn_hitung);

        // 🔹 Event klik tombol
        btnHitung.setOnClickListener(v -> {
            String inputStr = etPemasukan.getText().toString().trim();

            if (inputStr.isEmpty()) {
                etPemasukan.setError("Masukkan jumlah pemasukan!");
                return;
            }

            try {
                double pemasukan = Double.parseDouble(inputStr);

                double biayaOperasional = pemasukan * 0.40;
                double pajak = pemasukan * 0.05;
                double totalKeuntungan = pemasukan - biayaOperasional - pajak;

                // Format ke Rupiah
                NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("in", "ID"));

                tvOperasional.setText("Biaya Operasional (40%)\n" + nf.format(biayaOperasional));
                tvPajak.setText("Pajak 5%\n" + nf.format(pajak));
                tvTotal.setText("Total Keuntungan\n" + nf.format(totalKeuntungan));

            } catch (NumberFormatException e) {
                etPemasukan.setError("Input tidak valid");
            }
        });
    }
}
