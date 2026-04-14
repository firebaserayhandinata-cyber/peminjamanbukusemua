package com.example.peminjaman_buku;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class AdminPage extends AppCompatActivity {
    RecyclerView rvBuku;

    DatabaseReference database;
    private BukuAdapter adapter;
    private ArrayList<Buku> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_page);

        rvBuku = findViewById(R.id.list_buku);

        // ✅ BUTTON TAMBAH BUKU
        Button btnTambah = findViewById(R.id.button);
        btnTambah.setOnClickListener(v -> {
            Intent intent = new Intent(AdminPage.this, Admin.class);
            startActivity(intent);
        });

        // ✅ TAMBAHAN LOGOUT (button3 → ke Login)
        Button btnLogout = findViewById(R.id.button3);
        btnLogout.setOnClickListener(v -> {
            Intent intent = new Intent(AdminPage.this, Login.class);
            startActivity(intent);
            finish(); // biar gak bisa balik ke halaman ini
        });

        database = FirebaseDatabase.getInstance().getReference("buku");

        rvBuku = findViewById(R.id.list_buku);
        rvBuku.setHasFixedSize(true);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        rvBuku.setLayoutManager(layoutManager);
        rvBuku.setItemAnimator(new DefaultItemAnimator());

        tampilData();
    }

    private void tampilData() {
        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrayList = new ArrayList<>();

                for (DataSnapshot item : snapshot.getChildren()){
                    Buku buku = new Buku();
                    buku.setId_buku(item.child("id_buku").getValue(String.class));
                    buku.setJudul(item.child("judul_buku").getValue(String.class));
                    buku.setPenerbit(item.child("penerbit").getValue(String.class));
                    buku.setTahun(item.child("thn_penerbit").getValue(String.class));
                    buku.setStok(item.child("stock_buku").getValue(String.class));
                    buku.setRingkasan(item.child("tentang").getValue(String.class));
                    arrayList.add(buku);
                }
                adapter = new BukuAdapter(arrayList, AdminPage.this);
                rvBuku.setAdapter(adapter);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
}