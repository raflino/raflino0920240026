package com.example.presensiap;

import jakarta.persistence.*;

@Entity
public class Presensi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String kodeMk;
    private String course;
    private String date;
    private String jamPresensi;
    private int pertemuanKe;
    private String status;
    private String nimMhs;
    private String ruangan;
    private String dosenPengampu;

    // GETTERS
    public Long getId() { return id; }
    public String getKodeMk() { return kodeMk; }
    public String getCourse() { return course; }
    public String getDate() { return date; }
    public String getJamPresensi() { return jamPresensi; }
    public int getPertemuanKe() { return pertemuanKe; }
    public String getStatus() { return status; }
    public String getNimMhs() { return nimMhs; }
    public String getRuangan() { return ruangan; }
    public String getDosenPengampu() { return dosenPengampu; }

    // SETTERS
    public void setId(Long id) { this.id = id; }
    public void setKodeMk(String kodeMk) { this.kodeMk = kodeMk; }
    public void setCourse(String course) { this.course = course; }
    public void setDate(String date) { this.date = date; }
    public void setJamPresensi(String jamPresensi) { this.jamPresensi = jamPresensi; }
    public void setPertemuanKe(int pertemuanKe) { this.pertemuanKe = pertemuanKe; }
    public void setStatus(String status) { this.status = status; }
    public void setNimMhs(String nimMhs) { this.nimMhs = nimMhs; }
    public void setRuangan(String ruangan) { this.ruangan = ruangan; }
    public void setDosenPengampu(String dosenPengampu) { this.dosenPengampu = dosenPengampu; }
}