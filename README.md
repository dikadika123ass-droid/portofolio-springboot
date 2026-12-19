# Portofolio Web Berbasis Spring Boot

Portofolio pribadi Dika Prasetyawan berupa halaman web yang dijalankan dengan Spring Boot.
Data yang tampil di halaman juga dapat diakses melalui endpoint REST (JSON) dan diuji dengan HTTPie.

Tugas mata kuliah Pemrograman Terapan, Politeknik Kelapa Sawit Citra Widya Edukasi.

## Teknologi

- Java 21
- Spring Boot (Maven)
- Spring Web, Thymeleaf, dan Validation
- Bootstrap 5.3.3 dan CSS buatan sendiri
- Data disimpan di memori (List)

## Cara menjalankan

Prasyarat: JDK 21 sudah terpasang.

```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

Setelah aplikasi berjalan, buka http://localhost:8080 di browser.
Karena data disimpan di memori, data kembali ke awal setiap aplikasi dijalankan ulang.

## Endpoint

| Metode | Endpoint | Fungsi | Status |
|---|---|---|---|
| GET | `/` | Menampilkan halaman HTML portofolio | 200 |
| GET | `/api/profile` | Menampilkan data profil | 200 |
| GET | `/api/skills` | Menampilkan daftar keahlian | 200 |
| GET | `/api/projects` | Menampilkan daftar proyek | 200 |
| GET | `/api/projects/{id}` | Menampilkan detail satu proyek | 200 / 404 |
| POST | `/api/projects` | Menambah proyek | 201 / 400 |
| PUT | `/api/projects/{id}` | Mengubah proyek | 200 / 404 |
| DELETE | `/api/projects/{id}` | Menghapus proyek | 204 / 404 |
| POST | `/api/contact` | Menerima pesan dari formulir kontak | 201 / 400 |

## Sumber, aset, dan penggunaan AI

| Bagian | Sumber |
|---|---|
| Tampilan halaman (`index.html` dan `style.css`) | Dibantu Claude (Anthropic) dan ChatGPT |
| Penyesuaian endpoint (`ApiController`), model, validasi, dan README ini | Dibantu Claude (Anthropic) |
| Spring Boot, Thymeleaf, dan Bootstrap 5.3.3 | Sumber terbuka (Maven Central dan CDN jsDelivr) |
| Font Young Serif dan Karla | Google Fonts (SIL Open Font License) |
