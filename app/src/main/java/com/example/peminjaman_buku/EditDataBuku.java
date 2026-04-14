package com.example.peminjaman_buku;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;

public class EditDataBuku extends AppCompatActivity {
    private EditText editJudul, editPenerbit, editTahun, editRingkasan, id_buku2, editstok_buku;
    private Button btnsimpan_edit, btnbatal_edit;

    private DatabaseReference database = FirebaseDatabase.getInstance().getReference("buku");

    private String id_buku, judulbuku, pengarang, tahun, ringkasan, stock;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_databuku);

        editJudul = findViewById(R.id.edit_judul);
        editPenerbit = findViewById(R.id.edit_penerbit);
        id_buku2 = findViewById(R.id.editidbuku1);
        editPenerbit = findViewById(R.id.edit_penerbit);
        editstok_buku = findViewById(R.id.edit_stock);
        editTahun = findViewById(R.id.edit_tahun);
        btnsimpan_edit = findViewById(R.id.buttonsimpanedit);

        if (getIntent().hasExtra("id_buku") && getIntent().hasExtra("judul_buku") && getIntent().hasExtra("penerbit") && getIntent().hasExtra("stock_buku") && getIntent().hasExtra("thn_penerbit") && getIntent().hasExtra("tentang") ){
            id_buku = getIntent().getStringExtra("id_buku");
            judulbuku = getIntent().getStringExtra("judul_buku");
            pengarang = getIntent().getStringExtra("penerbit");
            stock = getIntent().getStringExtra("stock_buku");
            tahun = getIntent().getStringExtra("thn_penerbit");
            ringkasan = getIntent().getStringExtra("tentang");
        }

        id_buku2.setText(id_buku);
        editJudul.setText(judulbuku);
        editPenerbit.setText(pengarang);
        editstok_buku.setText(stock);
        editTahun.setText(tahun);
        editRingkasan.setText(ringkasan);

        btnsimpan_edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String judul_baru = editJudul.getText().toString();
                String pengarang_baru = editPenerbit.getText().toString();
                String tahun_baru = editTahun.getText().toString();
                String stock_baru = editstok_buku.getText().toString();
                String ringkasan_baru = editRingkasan.getText().toString();

                HashMap hashMap = new HashMap();
                hashMap.put("judul_buku", judul_baru);
                hashMap.put("penerbit", pengarang_baru);
                hashMap.put("thn_penerbit", tahun_baru);
                hashMap.put("stock_buku", stock_baru);
                hashMap.put("tentang", ringkasan_baru);


                database.child(id_buku).updateChildren(hashMap).addOnSuccessListener(new OnSuccessListener() {
                    @Override
                    public void onSuccess(Object o) {
                        Toast.makeText(getApplicationContext(), "Update data buku berhasil", Toast.LENGTH_SHORT).show();
                        Intent selesaiedit = new Intent(getApplicationContext(), Admin.class);
                        startActivity(selesaiedit);
                    }
                });

            }
        });

    }
}