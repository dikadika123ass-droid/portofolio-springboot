
package com.dika.portofoliospringboot.service;

import com.dika.portofoliospringboot.model.Profile;
import com.dika.portofoliospringboot.model.Skill;
import com.dika.portofoliospringboot.model.Project;
import com.dika.portofoliospringboot.model.ContactMessage;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class PortfolioService {

    // Data profil pribadi
    private final Profile profile = new Profile(
        "Dika Prasetyawan",
        "202515020",
        "D4 Teknologi Rekayasa Perangkat Lunak (TRPL)",
        "Politeknik Kelapa Sawit Citra Widya Edukasi",
        "dikaprastyan2@gmail.com",
        "https://github.com/dikadika123ass-droid",
        "https://www.linkedin.com/in/dika-prasetyawan-42768938a",
        "https://www.instagram.com/dika.ha.716?cnvx=MTY1OXU2enp1Z2tnYQ==",
        "Mahasiswa TRPL yang memiliki minat di bidang pengembangan perangkat lunak, UI/UX, public speaking, dan kewirausahaan."
    );

    // Daftar keahlian
    private final List<Skill> skills = Arrays.asList(
        new Skill("Public Speaking", "Mahir"),
        new Skill("HTML, CSS & JavaScript", "Menengah"),
        new Skill("MySQL & PostgreSQL", "Menengah"),
        new Skill("UI/UX Design (Figma)", "Menengah"),
        new Skill("Java & Spring Boot", "Pemula/Menengah")
    );

    // Daftar proyek
    private final List<Project> projects = new ArrayList<>();

    // Daftar pesan kontak
    private final List<ContactMessage> messages = new ArrayList<>();

    // ID otomatis untuk proyek dan pesan
    private int nextProjectId = 4;
    private int nextMessageId = 1;

    // Constructor untuk mengisi data awal proyek
    public PortfolioService() {

        projects.add(new Project(
            1,
            "Sistem IoT Deteksi Dini Penyakit Akar Kelapa Sawit",
            "Sistem pemantauan berbasis IoT menggunakan sensor bioelektrik, probe akar mikro, komunikasi LoRa, dan sinkronisasi data ke cloud.",
            "IoT, Sensor Bioelektrik, LoRa, Database Lokal"
        ));

        projects.add(new Project(
            2,
            "SAWIT RISK (WebGIS)",
            "Aplikasi web sistem informasi geografis untuk pemetaan spasial dan mitigasi risiko penyakit pada perkebunan kelapa sawit.",
            "WebGIS, Figma, SVG, HTML/CSS/JS"
        ));

        projects.add(new Project(
            3,
            "KARSAKA (Kendaraan Informasi Sistem Kampus)",
            "Aplikasi web untuk mendigitalisasi penjadwalan kendaraan operasional dan supir kampus bagi dosen serta staf.",
            "HTML, CSS, JavaScript, Relational Database"
        ));
    }

    // Mengambil data profil
    public Profile getProfile() {
        return profile;
    }

    // Mengambil daftar keahlian
    public List<Skill> getSkills() {
        return skills;
    }

    // Mengambil semua proyek
    public List<Project> getProjects() {
        return projects;
    }

    // Mengambil proyek berdasarkan ID
    public Project getProjectById(int id) {
        return projects.stream()
            .filter(project -> project.getId() == id)
            .findFirst()
            .orElse(null);
    }

    // Menambahkan proyek baru
    public Project addProject(Project project) {
        project.setId(nextProjectId++);
        projects.add(project);
        return project;
    }

    // Mengubah proyek berdasarkan ID
    public Project updateProject(int id, Project updatedProject) {
        Project existingProject = getProjectById(id);

        if (existingProject == null) {
            return null;
        }

        existingProject.setJudul(updatedProject.getJudul());
        existingProject.setDeskripsi(updatedProject.getDeskripsi());
        existingProject.setTeknologi(updatedProject.getTeknologi());

        return existingProject;
    }

    // Menghapus proyek berdasarkan ID
    public boolean deleteProject(int id) {
        Project project = getProjectById(id);

        if (project == null) {
            return false;
        }

        projects.remove(project);
        return true;
    }

    // Menambahkan pesan kontak
    public ContactMessage addContactMessage(ContactMessage message) {
        message.setId(nextMessageId++);
        messages.add(message);
        return message;
    }

    // Mengambil semua pesan kontak
    public List<ContactMessage> getMessages() {
        return messages;
    }
}
