
package com.dika.portofoliospringboot.model;

public class Skill {

    // Nama keahlian
    private String name;

    // Tingkat penguasaan
    private String level;

    // Constructor
    public Skill(String name, String level) {
        this.name = name;
        this.level = level;
    }

    // Getter dan Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLevel() {
        return level;
    }

    public void setLevel(String level) {
        this.level = level;
    }
}
