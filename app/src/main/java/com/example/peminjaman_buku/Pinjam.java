package com.example.peminjaman_buku;

public class Pinjam {

    private String id_buku, judul_buku, stock_buku, tentang;

    public Pinjam() {

    }

    public Pinjam(String id_buku, String judul_buku, String stock_buku, String tentang) {
        this.id_buku = id_buku;
        this.judul_buku = judul_buku;
        this.stock_buku = stock_buku;
        this.tentang = tentang;
    }

    public String getId_buku() {
        return id_buku;
    }

    public void setId_buku(String id_buku) {
        this.id_buku = id_buku;
    }

    public String getJudul_buku() {
        return judul_buku;
    }

    public void setJudul_buku(String judul_buku) {
        this.judul_buku = judul_buku;
    }

    public String getStock_buku() {
        return stock_buku;
    }

    public void setStock_buku(String stock_buku) {
        this.stock_buku = stock_buku;
    }

    public String getTentang() {
        return tentang;
    }

    public void setTentang(String tentang) {
        this.tentang = tentang;
    }
}