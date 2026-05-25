/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugaspbo3;

/**
 *
 * @author Banjarmasin123
 */
public class Mahasiswaberprestasi extends Mahasiswa {
 
    // 2 Atribut tambahan
    private String penghargaan;
    private boolean beasiswaAktif;
 
    // Constructor turunan
    public Mahasiswaberprestasi(int id, String nama, String jurusan, double ipk, int semester,
                                 String penghargaan, boolean beasiswaAktif) {
        super(id, nama, jurusan, ipk, semester); // memanggil constructor parent
        this.penghargaan = penghargaan;
        this.beasiswaAktif = beasiswaAktif;
    }
 
    // =============================================
    // 2 METHOD TAMBAHAN
    // =============================================
 
    // Method 1 dengan nilai balik: mendapatkan status beasiswa
    public String getStatusBeasiswa() {
        if (beasiswaAktif) {
            return getNama() + " mendapatkan beasiswa aktif dengan penghargaan: " + penghargaan;
        } else {
            return getNama() + " tidak memiliki beasiswa aktif saat ini.";
        }
    }
 
    // Method 2 tanpa nilai balik: menampilkan profil lengkap
    public void tampilkanProfilLengkap() {
        System.out.println("=== Profil Mahasiswa Berprestasi ===");
        System.out.println("Info Dasar   : " + getInfo());
        System.out.println("Penghargaan  : " + penghargaan);
        System.out.println("Beasiswa     : " + (beasiswaAktif ? "Aktif" : "Tidak Aktif"));
        System.out.println("====================================");
    }
 
    // Getter & Setter tambahan
    public String getPenghargaan() { return penghargaan; }
    public void setPenghargaan(String penghargaan) { this.penghargaan = penghargaan; }
 
    public boolean isBeasiswaAktif() { return beasiswaAktif; }
    public void setBeasiswaAktif(boolean beasiswaAktif) { this.beasiswaAktif = beasiswaAktif; }
}
