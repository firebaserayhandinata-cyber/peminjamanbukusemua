package com.example.peminjaman_buku;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.HashMap;
import java.util.List;

public class PinjamAdapter extends RecyclerView.Adapter<PinjamAdapter.MyViewHolder>{
    List<Pinjam> mList;
    Context context;
    DatabaseReference database = FirebaseDatabase.getInstance().getReference("buku");


    public PinjamAdapter(List<Pinjam> mList, Context context) {
        this.mList = mList;
        this.context = context;
    }

    @NonNull
    @Override
    public PinjamAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_pinjam, parent, false);
        return new PinjamAdapter.MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PinjamAdapter.MyViewHolder holder, int position) {

        final Pinjam item = mList.get(position);
        holder.tvId.setText("ID : "+ item.getId_buku());
        holder.tvJudul.setText("Judul : " + item.getJudul_buku());
        holder.tvStok.setText("Stock : " + item.getStock_buku());
        holder.tvRingkasan.setText("Ringkasan : " + item.getTentang());

        holder.btnPinjam.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (item.getId_buku() == null) {
                    Toast.makeText(context, "Gagal: ID Buku kosong atau tidak terbaca!", Toast.LENGTH_LONG).show();
                    return; // Perintah 'return' ini akan menghentikan kode ke bawah agar tidak Crash
                }
                DatabaseReference bookRef = database.child(item.getId_buku());
                bookRef.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            String stockString = snapshot.child("stock_buku").getValue(String.class);
                            if (stockString != null && !stockString.isEmpty()) {
                                try{
                                    int stockAngka = Integer.parseInt(stockString);
                                    if (stockAngka > 0) {
                                        int stockBaru = stockAngka - 1;
                                        String stockSiapSimpan = String.valueOf(stockBaru);
                                        bookRef.child("stock_buku").setValue(stockSiapSimpan).addOnSuccessListener(new OnSuccessListener<Void>() {
                                            @Override
                                            public void onSuccess(Void unused) {
                                                Toast.makeText(context, "Berhasil dipinjam!", Toast.LENGTH_SHORT).show();
                                                item.setStock_buku(stockSiapSimpan);
                                                notifyItemChanged(holder.getAdapterPosition());
                                            }
                                        });

                                    }

                                } catch (NumberFormatException e) {
                                    Toast.makeText(context, "Data stok rusak (bukan angka)", Toast.LENGTH_SHORT).show();
                                    holder.btnPinjam.setEnabled(true);
                                    holder.btnPinjam.setText("Pinjam Buku");
                                }
                            }
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView tvId, tvJudul, tvStok, tvRingkasan;
        private Button btnPinjam;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            tvId = itemView.findViewById(R.id.pinjam_id);
            tvJudul = itemView.findViewById(R.id.pinjam_judul);
            tvStok = itemView.findViewById(R.id.pinjam_stock);
            tvRingkasan = itemView.findViewById(R.id.pinjam_ringkasan);
//            btnEdit = itemView.findViewById(R.id.btn_edit);
//            btnHapus = itemView.findViewById(R.id.btn_hapus);
            btnPinjam = itemView.findViewById(R.id.btn_pinjam_buku);
        }
    }
}