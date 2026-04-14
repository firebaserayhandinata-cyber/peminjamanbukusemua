package com.example.peminjaman_buku;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Pinjam_buku extends AppCompatActivity {

    RecyclerView rvlistpinjam;

    DatabaseReference database;
    private PinjamAdapter adapter;
    private ArrayList<Pinjam> arrayList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pinjam_buku);
        rvlistpinjam = findViewById(R.id.list_bukuu);

        database = FirebaseDatabase.getInstance().getReference("buku");

        rvlistpinjam = findViewById(R.id.list_bukuu);
        rvlistpinjam.setHasFixedSize(true);
        RecyclerView.LayoutManager layoutManager = new LinearLayoutManager(this);
        rvlistpinjam.setLayoutManager(layoutManager);
        rvlistpinjam.setItemAnimator(new DefaultItemAnimator());

        tampilDataPinjam();
    }

    private void tampilDataPinjam() {
        database.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                arrayList = new ArrayList<>();

                for (DataSnapshot item : snapshot.getChildren()){
                    Pinjam pinjam = new Pinjam();
                    pinjam.setId_buku(item.child("id_buku").getValue(String.class));
                    pinjam.setJudul_buku(item.child("judul_buku").getValue(String.class));
                    pinjam.setStock_buku(item.child("stock_buku").getValue(String.class));
                    pinjam.setTentang(item.child("tentang").getValue(String.class));
                    arrayList.add(pinjam);
                }
                adapter = new PinjamAdapter(arrayList, Pinjam_buku.this);
                rvlistpinjam.setAdapter(adapter);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(getApplicationContext(), "Terjadi kesalahan pada database: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}