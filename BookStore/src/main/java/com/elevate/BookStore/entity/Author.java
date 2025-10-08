package com.elevate.BookStore.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "authors")
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(length = 2000)
    private String bio;

    public Author() {}
    public Author(String name, String bio) { this.name = name; this.bio = bio; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    @Override public String toString() {
        return "Author{" + "id=" + id + ", name='" + name + '\'' + '}';
    }
}
