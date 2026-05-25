/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.tugaspbo3;

/**
 *
 * @author Banjarmasin123
 */
public class Main {
 
    public static void main(String[] args) {
 
        System.out.println("╔══════════════════════════════════════════════╗");
        System.out.println("║        TUGAS JAVA - CLASS MAHASISWA          ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
 
        // =============================================
        // OBJECT UNTUK TIAP CONSTRUCTOR
        // =============================================
 
        // Object dari Constructor 1 (tanpa parameter)
        Mahasiswa mhs1 = new Mahasiswa();
        mhs1.setId(1);
        mhs1.setNama("Budi Santoso");
        mhs1.setJurusan("Teknik Informatika");
        mhs1.setIpk(3.75);
        mhs1.setSemester(4);
 
        // Object dari Constructor 2 (id dan nama saja)
        Mahasiswa mhs2 = new Mahasiswa(2, "Siti Rahayu");
        mhs2.setJurusan("Sistem Informasi");
        mhs2.setIpk(3.50);
        mhs2.setSemester(2);
 
        // Object dari Constructor 3 (semua parameter)
        Mahasiswa mhs3 = new Mahasiswa(3, "Andi Wijaya", "Teknik Elektro", 3.90, 6);
 
        // =============================================
        // JALANKAN SEMUA METHOD - mhs1
        // =============================================
        System.out.println("──────────────────────────────────────────────");
        System.out.println("▶ OBJECT 1 (Constructor Default): " + mhs1.getNama());
        System.out.println("──────────────────────────────────────────────");
        System.out.println("Info    : " + mhs1.getInfo());
        mhs1.tampilkanCreate();
        mhs1.tampilkanRead();
        mhs1.tampilkanUpdate();
        mhs1.tampilkanDelete();
 
        // =============================================
        // JALANKAN SEMUA METHOD - mhs2
        // =============================================
        System.out.println("\n──────────────────────────────────────────────");
        System.out.println("▶ OBJECT 2 (Constructor 2 Param): " + mhs2.getNama());
        System.out.println("──────────────────────────────────────────────");
        System.out.println("Info    : " + mhs2.getInfo());
        mhs2.tampilkanCreate();
        mhs2.tampilkanRead();
        mhs2.tampilkanUpdate();
        mhs2.tampilkanDelete();
 
        // =============================================
        // JALANKAN SEMUA METHOD - mhs3
        // =============================================
        System.out.println("\n──────────────────────────────────────────────");
        System.out.println("▶ OBJECT 3 (Constructor Full Param): " + mhs3.getNama());
        System.out.println("──────────────────────────────────────────────");
        System.out.println("Info    : " + mhs3.getInfo());
        mhs3.tampilkanCreate();
        mhs3.tampilkanRead();
        mhs3.tampilkanUpdate();
        mhs3.tampilkanDelete();
 
        // =============================================
        // OBJECT DARI CLASS TURUNAN: MahasiswaBerprestasi
        // =============================================
        System.out.println("\n╔══════════════════════════════════════════════╗");
        System.out.println("║       CLASS TURUNAN: MahasiswaBerprestasi    ║");
        System.out.println("╚══════════════════════════════════════════════╝\n");
 
        Mahasiswaberprestasi mbp = new Mahasiswaberprestasi(
                4, "Dewi Anggraini", "Teknik Informatika", 3.95, 8,
                "Mahasiswa Terbaik 2024", true
        );
 
        // Jalankan semua method (warisan + tambahan)
        System.out.println("Info Dasar  : " + mbp.getInfo());
        mbp.tampilkanCreate();
        mbp.tampilkanRead();
        mbp.tampilkanUpdate();
        mbp.tampilkanDelete();
 
        System.out.println("\nStatus Beasiswa: " + mbp.getStatusBeasiswa());
        System.out.println();
        mbp.tampilkanProfilLengkap();
 
    }
}

