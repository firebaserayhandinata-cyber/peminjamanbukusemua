package com.example.peminjaman_buku;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class Admin extends AppCompatActivity {
    EditText inpt_judul, inpt_penerbit, inpt_tahun, inpt_ringkasan, stock_buku, id_buku;
    Button btn_simpan, btn_batal;
    DatabaseReference database;

    String id_lama = null; // 🔥 penanda edit atau tambah

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin);

        inpt_judul = findViewById(R.id.in_judul);
        inpt_penerbit = findViewById(R.id.in_penerbit);
        inpt_tahun = findViewById(R.id.in_tahun);
        inpt_ringkasan = findViewById(R.id.in_ringkasan);
        stock_buku = findViewById(R.id.stock);
        id_buku = findViewById(R.id.idbuku1);
        btn_simpan = findViewById(R.id.buttonsimpan);
        btn_batal = findViewById(R.id.buttonbatal);

        // 🔥 AMBIL DATA DARI EDIT
        Intent intent = getIntent();
        if (intent.hasExtra("id_buku")) {
            id_lama = intent.getStringExtra("id_buku");

            id_buku.setText(id_lama);
            inpt_judul.setText(intent.getStringExtra("judul_buku"));
            inpt_penerbit.setText(intent.getStringExtra("penerbit"));
            inpt_tahun.setText(intent.getStringExtra("thn_penerbit"));
            stock_buku.setText(intent.getStringExtra("stock_buku"));
            inpt_ringkasan.setText(intent.getStringExtra("tentang"));
        }

        btn_batal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent keluar = new Intent(getApplicationContext(), AdminPage.class);
                startActivity(keluar);
                finish();
            }
        });

        btn_simpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                database = FirebaseDatabase.getInstance().getReference("buku");

                String id = id_buku.getText().toString();
                String jdl = inpt_judul.getText().toString();
                String penerbit = inpt_penerbit.getText().toString();
                String tahunterbit = inpt_tahun.getText().toString();
                String ringkasan = inpt_ringkasan.getText().toString();
                String stockbuku = stock_buku.getText().toString();

                if(jdl.isEmpty() || penerbit.isEmpty() || tahunterbit.isEmpty() || ringkasan.isEmpty()){
                    Toast.makeText(getApplicationContext(), "Data masih ada yang kosong!", Toast.LENGTH_SHORT).show();
                } else{

                    // 🔥 MODE EDIT (UPDATE DATA)
                    if(id_lama != null){
                        database.child(id_lama).child("id_buku").setValue(id);
                        database.child(id_lama).child("judul_buku").setValue(jdl);
                        database.child(id_lama).child("penerbit").setValue(penerbit);
                        database.child(id_lama).child("thn_penerbit").setValue(tahunterbit);
                        database.child(id_lama).child("stock_buku").setValue(stockbuku);
                        database.child(id_lama).child("tentang").setValue(ringkasan);

                        Toast.makeText(getApplicationContext(), "Data berhasil diupdate", Toast.LENGTH_SHORT).show();
                    }
                    // 🔥 MODE TAMBAH DATA BARU
                    else{
                        database.child(id).child("id_buku").setValue(id);
                        database.child(id).child("judul_buku").setValue(jdl);
                        database.child(id).child("penerbit").setValue(penerbit);
                        database.child(id).child("thn_penerbit").setValue(tahunterbit);
                        database.child(id).child("stock_buku").setValue(stockbuku);
                        database.child(id).child("tentang").setValue(ringkasan);

                        Toast.makeText(getApplicationContext(), "Buku berhasil ditambahkan", Toast.LENGTH_SHORT).show();
                    }

                    Intent halamanadmin = new Intent(getApplicationContext(), AdminPage.class);
                    startActivity(halamanadmin);
                    finish();
                }
            }
        });
    }
}