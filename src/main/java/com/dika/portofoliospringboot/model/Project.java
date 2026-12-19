
package com.dika.portofoliospringboot.model;

import jakarta.validation.constraints.NotBlank;

public class Project {

    // ID unik setiap proyek (dibuat otomatis oleh server)
    private Integer id;

    // Judul proyek wajib diisi
    @NotBlank(message = "Judul tidak boleh kosong")
    private String judul;

    // Deskripsi proyek wajib diisi
    @NotBlank(message = "Deskripsi tidak boleh kosong")
    private String deskripsi;

    // Teknologi yang digunakan, dipisahkan koma. Contoh: "Spring Boot, Thymeleaf"
    @NotBlank(message = "Teknologi tidak boleh kosong")
    private String teknologi;

    // Constructor kosong (dibutuhkan untuk membaca JSON dari request)
    public Project() {
    }

    // Constructor dengan parameter
    public Project(Integer id, String judul, String deskripsi, String teknologi) {
        this.id = id;
        this.judul = judul;
        this.deskripsi = deskripsi;
        this.teknologi = teknologi;
    }

    // Getter dan Setter
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public void setDeskripsi(String deskripsi) {
        this.deskripsi = deskripsi;
    }

    public String getTeknologi() {
        return teknologi;
    }

    public void setTeknologi(String teknologi) {
        this.teknologi = teknologi;
    }
}
