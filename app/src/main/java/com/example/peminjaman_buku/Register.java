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

public class Register extends AppCompatActivity {
    EditText inpt_nama, inpt_nis, inpt_pass;
    Button btn_daftar;
    DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);


        inpt_nis = findViewById(R.id.inptnis);
        inpt_nama = findViewById(R.id.inptnama);
        inpt_pass = findViewById(R.id.inptpass);
        btn_daftar = findViewById(R.id.daftarregis);
        database = FirebaseDatabase.getInstance().getReferenceFromUrl("https://peminjamanbukurd-default-rtdb.firebaseio.com/");

        btn_daftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nis_siswa = inpt_nis.getText().toString();
                String nama_siswa = inpt_nama.getText().toString();
                String password = inpt_pass.getText().toString();

                if(nis_siswa.isEmpty() || nama_siswa.isEmpty() || password.isEmpty()){
                    Toast.makeText(getApplicationContext(), "Data masih ada yang kosong!", Toast.LENGTH_SHORT).show();
                } else{
                    database = FirebaseDatabase.getInstance().getReference("pengguna");
                    database.child(nis_siswa).child("nis").setValue(nis_siswa);
                    database.child(nis_siswa).child("nama").setValue(nama_siswa);
                    database.child(nis_siswa).child("password").setValue(password);

                    Toast.makeText(getApplicationContext(), "Pendaftaran Sukses!", Toast.LENGTH_SHORT).show();
                    Intent masuk = new Intent(getApplicationContext(), Login.class);
                    startActivity(masuk);
                }
            }
        });

    }
}