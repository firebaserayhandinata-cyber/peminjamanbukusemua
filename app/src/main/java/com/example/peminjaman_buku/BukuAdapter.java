package com.example.peminjaman_buku;

import static androidx.core.content.ContextCompat.startActivity;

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

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;


public class BukuAdapter extends RecyclerView.Adapter<BukuAdapter.MyViewHolder> {

    List<Buku> mList;
    Context context;
    DatabaseReference database = FirebaseDatabase.getInstance().getReference("buku");


    public BukuAdapter(List<Buku> mList, Context context) {
        this.mList = mList;
        this.context = context;
    }

    @NonNull
    @Override
    public BukuAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_buku, parent, false);
        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BukuAdapter.MyViewHolder holder, int position) {

        final Buku item = mList.get(position);
        holder.tvId.setText("ID Buku : " + item.getId_buku());
        holder.tvJudul.setText("Judul : " + item.getJudul());
        holder.tvPenerbit.setText("Penerbit : " + item.getPenerbit());
        holder.tvTahun.setText("Tahun : " + item.getTahun());
        holder.tvStok.setText("Stock : " + item.getStok());
        holder.tvRingkasan.setText("Ringkasan : " + item.getRingkasan());

        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String id = item.getId_buku();
                String judul = item.getJudul();
                String pengarang = item.getPenerbit();
                String stock = item.getStok();
                String tahun = item.getTahun();
                String ringkasan = item.getRingkasan();


                Intent edit = new Intent(context, EditDataBuku.class);
                edit.putExtra("id_buku", id);
                edit.putExtra("judul_buku", judul);
                edit.putExtra("penerbit", pengarang);
                edit.putExtra("thn_penerbit", tahun);
                edit.putExtra("stock_buku", stock);
                edit.putExtra("tentang", ringkasan);
                context.startActivity(edit);

            }
        });

        holder.btnEdit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent edit = new Intent(context, Admin.class);

                edit.putExtra("id_buku", item.getId_buku());
                edit.putExtra("judul_buku", item.getJudul());
                edit.putExtra("penerbit", item.getPenerbit());
                edit.putExtra("thn_penerbit", item.getTahun());
                edit.putExtra("stock_buku", item.getStok());
                edit.putExtra("tentang", item.getRingkasan());

                context.startActivity(edit);
            }
        });

        holder.btnHapus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                int pos = holder.getAdapterPosition();

                database.child(item.getId_buku()).removeValue().addOnSuccessListener(unused -> {
                    mList.remove(pos);
                    notifyItemRemoved(pos);
                    notifyItemRangeChanged(pos, mList.size());

                    Toast.makeText(context, "Data berhasil dihapus", Toast.LENGTH_SHORT).show();
                });

            }
        });
    }

    @Override
    public int getItemCount() {
        return mList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {

        private TextView tvId, tvJudul, tvPenerbit, tvTahun, tvStok, tvRingkasan;
        private Button btnEdit, btnHapus, btnPinjam;

        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            tvId = itemView.findViewById(R.id.id_buku);
            tvJudul = itemView.findViewById(R.id.judul_buku);
            tvPenerbit = itemView.findViewById(R.id.penerbit);
            tvTahun = itemView.findViewById(R.id.tahun);
            tvStok = itemView.findViewById(R.id.stock);
            tvRingkasan = itemView.findViewById(R.id.ringkasan);
            btnEdit = itemView.findViewById(R.id.btn_edit);
            btnHapus = itemView.findViewById(R.id.btn_hapus);
//            btnPinjam = itemView.findViewById(R.id.btn);
        }
    }
}