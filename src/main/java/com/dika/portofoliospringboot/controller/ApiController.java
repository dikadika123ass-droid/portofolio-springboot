
package com.dika.portofoliospringboot.controller;

import com.dika.portofoliospringboot.model.ContactMessage;
import com.dika.portofoliospringboot.model.Profile;
import com.dika.portofoliospringboot.model.Project;
import com.dika.portofoliospringboot.model.Skill;
import com.dika.portofoliospringboot.service.PortfolioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {

    private final PortfolioService portfolioService;

    public ApiController(PortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    // GET /api/profile : menampilkan data profil
    @GetMapping("/profile")
    public Profile getProfile() {
        return portfolioService.getProfile();
    }

    // GET /api/skills : menampilkan daftar keahlian
    @GetMapping("/skills")
    public List<Skill> getSkills() {
        return portfolioService.getSkills();
    }

    // GET /api/projects : menampilkan daftar proyek
    @GetMapping("/projects")
    public List<Project> getProjects() {
        return portfolioService.getProjects();
    }

    // GET /api/projects/{id} : menampilkan detail satu proyek (200 / 404)
    @GetMapping("/projects/{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable int id) {
        Project project = portfolioService.getProjectById(id);

        if (project == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(project);
    }

    // POST /api/projects : menambah proyek (201 / 400)
    @PostMapping("/projects")
    public ResponseEntity<Project> addProject(@Valid @RequestBody Project project) {
        Project savedProject = portfolioService.addProject(project);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedProject);
    }

    // PUT /api/projects/{id} : mengubah proyek (200 / 404)
    @PutMapping("/projects/{id}")
    public ResponseEntity<Project> updateProject(@PathVariable int id,
                                                 @RequestBody Project project) {
        Project updatedProject = portfolioService.updateProject(id, project);

        if (updatedProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProject);
    }

    // DELETE /api/projects/{id} : menghapus proyek (204 / 404)
    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable int id) {
        boolean deleted = portfolioService.deleteProject(id);

        if (!deleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }

    // POST /api/contact : menerima pesan dari formulir kontak (201 / 400)
    @PostMapping("/contact")
    public ResponseEntity<ContactMessage> sendMessage(
            @Valid @RequestBody ContactMessage contactMessage) {

        ContactMessage savedMessage =
                portfolioService.addContactMessage(contactMessage);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedMessage);
    }
}
