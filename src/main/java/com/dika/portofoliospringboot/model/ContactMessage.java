
package com.dika.portofoliospringboot.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class ContactMessage {

    // ID pesan (dibuat otomatis oleh server)
private Integer id;

    // Nama pengirim wajib diisi
    @NotBlank(message = "Nama tidak boleh kosong")
    private String nama;

    // Email wajib diisi dan harus berformat email
    @NotBlank(message = "Email tidak boleh kosong")
    @Email(message = "Format email tidak valid")
    private String email;

    // Isi pesan wajib diisi
    @NotBlank(message = "Pesan tidak boleh kosong")
    private String pesan;

    // Constructor kosong (dibutuhkan untuk membaca JSON dari request)
    public ContactMessage() {
    }

    // Constructor dengan parameter
    public ContactMessage(Integer id, String nama, String email, String pesan) {
        this.id = id;
        this.nama = nama;
        this.email = email;
        this.pesan = pesan;
    }

    // Getter dan Setter
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPesan() {
        return pesan;
    }

    public void setPesan(String pesan) {
        this.pesan = pesan;
    }
}
