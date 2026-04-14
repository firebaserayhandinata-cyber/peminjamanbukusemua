package com.example.peminjaman_buku;

public class Buku {
    private String id_buku, judul, penerbit, tahun, stok, ringkasan;

    public Buku(){

    }




    public Buku(String id_buku, String judul, String penerbit, String tahun, String stok, String ringkasan) {
        this.id_buku = id_buku;
        this.judul = judul;
        this.penerbit = penerbit;
        this.tahun = tahun;
        this.stok = stok;
        this.ringkasan = ringkasan;
    }

    public String getId_buku() {
        return id_buku;
    }

    public void setId_buku(String id_buku) {
        this.id_buku = id_buku;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenerbit() {
        return penerbit;
    }

    public void setPenerbit(String penerbit) {
        this.penerbit = penerbit;
    }

    public String getTahun() {
        return tahun;
    }

    public void setTahun(String tahun) {
        this.tahun = tahun;
    }

    public String getStok() {
        return stok;
    }

    public void setStok(String stok) {
        this.stok = stok;
    }

    public String getRingkasan() {
        return ringkasan;
    }

    public void setRingkasan(String ringkasan) {
        this.ringkasan = ringkasan;
    }
}