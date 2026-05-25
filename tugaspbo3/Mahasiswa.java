/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tugaspbo3;

/**
 *
 * @author Banjarmasin123
 */
public class Mahasiswa {
 
    // 5 Atribut
    private int id;
    private String nama;
    private String jurusan;
    private double ipk;
    private int semester;
 
    // =============================================
    // 3 CONSTRUCTOR
    // =============================================
 
    // Constructor 1: Tanpa parameter
    public Mahasiswa() {
        this.id = 0;
        this.nama = "";
        this.jurusan = "";
        this.ipk = 0.0;
        this.semester = 0;
    }
 
    // Constructor 2: Dengan sebagian parameter
    public Mahasiswa(int id, String nama) {
        this.id = id;
        this.nama = nama;
        this.jurusan = "Belum ditentukan";
        this.ipk = 0.0;
        this.semester = 1;
    }
 
    // Constructor 3: Dengan semua parameter
    public Mahasiswa(int id, String nama, String jurusan, double ipk, int semester) {
        this.id = id;
        this.nama = nama;
        this.jurusan = jurusan;
        this.ipk = ipk;
        this.semester = semester;
    }
 
    // =============================================
    // METHOD DENGAN NILAI BALIK (return value)
    // =============================================
 
    // CREATE - Mengembalikan string SQL INSERT
    public String create() {
        return "INSERT INTO mahasiswa (id, nama, jurusan, ipk, semester) VALUES ("
                + id + ", '" + nama + "', '" + jurusan + "', " + ipk + ", " + semester + ");";
    }
 
    // READ - Mengembalikan string SQL SELECT
    public String read() {
        return "SELECT * FROM mahasiswa WHERE id = " + id + ";";
    }
 
    // UPDATE - Mengembalikan string SQL UPDATE
    public String update() {
        return "UPDATE mahasiswa SET nama='" + nama + "', jurusan='" + jurusan
                + "', ipk=" + ipk + ", semester=" + semester + " WHERE id=" + id + ";";
    }
 
    // DELETE - Mengembalikan string SQL DELETE
    public String delete() {
        return "DELETE FROM mahasiswa WHERE id = " + id + ";";
    }
 
    // Method dengan nilai balik: mendapatkan info mahasiswa
    public String getInfo() {
        return "ID: " + id + " | Nama: " + nama + " | Jurusan: " + jurusan
                + " | IPK: " + ipk + " | Semester: " + semester;
    }
 
    // =============================================
    // METHOD TANPA NILAI BALIK (void)
    // =============================================
 
    // Menampilkan SQL CREATE ke konsol
    public void tampilkanCreate() {
        System.out.println("[CREATE] " + create());
    }
 
    // Menampilkan SQL READ ke konsol
    public void tampilkanRead() {
        System.out.println("[READ]   " + read());
    }
 
    // Menampilkan SQL UPDATE ke konsol
    public void tampilkanUpdate() {
        System.out.println("[UPDATE] " + update());
    }
 
    // Menampilkan SQL DELETE ke konsol
    public void tampilkanDelete() {
        System.out.println("[DELETE] " + delete());
    }
 
    // =============================================
    // GETTER & SETTER
    // =============================================
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
 
    public String getNama() { return nama; }
    public void setNama(String nama) { this.nama = nama; }
 
    public String getJurusan() { return jurusan; }
    public void setJurusan(String jurusan) { this.jurusan = jurusan; }
 
    public double getIpk() { return ipk; }
    public void setIpk(double ipk) { this.ipk = ipk; }
 
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
}
