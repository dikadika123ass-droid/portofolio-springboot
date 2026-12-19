
package com.dika.portofoliospringboot.model;

public class Profile {

    // Identitas pribadi
    private String name;
    private String nim;
    private String programStudi;
    private String institusi;

    // Informasi kontak dan media sosial
    private String email;
    private String github;
    private String linkedin;
    private String instagram;

    // Deskripsi singkat
    private String description;

    // Constructor
    public Profile(String name, String nim, String programStudi,
                   String institusi, String email, String github,
                   String linkedin, String instagram, String description) {

        this.name = name;
        this.nim = nim;
        this.programStudi = programStudi;
        this.institusi = institusi;
        this.email = email;
        this.github = github;
        this.linkedin = linkedin;
        this.instagram = instagram;
        this.description = description;
    }

    // Getter dan Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNim() {
        return nim;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public String getProgramStudi() {
        return programStudi;
    }

    public void setProgramStudi(String programStudi) {
        this.programStudi = programStudi;
    }

    public String getInstitusi() {
        return institusi;
    }

    public void setInstitusi(String institusi) {
        this.institusi = institusi;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGithub() {
        return github;
    }

    public void setGithub(String github) {
        this.github = github;
    }

    public String getLinkedin() {
        return linkedin;
    }

    public void setLinkedin(String linkedin) {
        this.linkedin = linkedin;
    }

    public String getInstagram() {
        return instagram;
    }

    public void setInstagram(String instagram) {
        this.instagram = instagram;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
