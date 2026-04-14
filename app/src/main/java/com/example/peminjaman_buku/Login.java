package com.example.peminjaman_buku;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Login extends AppCompatActivity {

    EditText input_nis, input_pass;
    Button button_masuk, button_daftar;

    DatabaseReference database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        input_nis = findViewById(R.id.editNis);
        input_pass = findViewById(R.id.editPass);
        button_masuk = findViewById(R.id.btnmasuk);
        button_daftar = findViewById(R.id.btndaftar);


        button_masuk.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String nis_siswa = input_nis.getText().toString();
                String password = input_pass.getText().toString();

                database = FirebaseDatabase.getInstance().getReference("pengguna");

                if (nis_siswa.isEmpty() || password.isEmpty()) {
                    Toast.makeText(getApplicationContext(), "Username atau Password kosong!", Toast.LENGTH_SHORT).show();
                } else if (nis_siswa.equals("admin") && password.equals("admin")) {
                    Toast.makeText(getApplicationContext(), "Login berhasil sebagai Admin", Toast.LENGTH_SHORT).show();
                    Intent admin = new Intent(getApplicationContext(), AdminPage.class);
                    startActivity(admin);
                } else {
                    database.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot snapshot) {
                            if(snapshot.child(nis_siswa).exists()){
                                if(snapshot.child(nis_siswa).child("password").getValue(String.class).equals(password)){
                                    Toast.makeText(getApplicationContext(), "Login berhasil", Toast.LENGTH_SHORT).show();
                                    Intent admin = new Intent(getApplicationContext(), Pinjam_buku.class);
                                    startActivity(admin);
                                }
                            } else {
                                Toast.makeText(getApplicationContext(), "Akun Tidak Ada!", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {

                        }
                    });
                }
            }
        });

        button_daftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent register = new Intent(getApplicationContext(), Register.class);
                startActivity(register);
            }
        });
    }
}