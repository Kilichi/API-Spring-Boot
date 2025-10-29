package com.example.demo.model;

import jakarta.persistence.*;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name="pelicula")
@EntityListeners(AuditingEntityListener.class)
public class Pelicula {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long id;

    @Column(name="titulo")
    private String titulo;

    @Column(name="autor")
    private String autor;

    @Column(name="actor_principal")
    private String actorPrincipal;

    public Pelicula() {}

    public Pelicula(long id, String titulo, String autor, String actorPrincipal) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.actorPrincipal = actorPrincipal;
    }

    // Id
    public long getId(){
        return this.id;
    }
    public void setId(long Id){
        this.id = Id;
    }

    // Titulo
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    // Author
    public String getAutor() {
        return this.autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Actor
    public String getActorPrincipal() {
        return actorPrincipal;
    }
    public void setActorPrincipal(String actorPrincipal) {
        this.actorPrincipal = actorPrincipal;
    }


}
