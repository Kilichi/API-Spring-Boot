package com.example.demo.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.util.Date;

@Entity
@Table(name="users")
@EntityListeners(AuditingEntityListener.class)
public class Person {

    // Forma de generar ID unica
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column (name="name")
    private String name;

    @Column(name="user_name")
    private String userName;

    @Column(name="date_registry")
    @CreatedDate
    private Date date;

    // Necesitamos inicializar el objeto primero y luego hacer el constructor parametrizado
    public Person(){

    }

    // Constructor parametrizado
    public Person(Long id, String name, String userName, Date date) {
        this.id = id;
        this.userName = userName;
        this.date = date;
    }

    // Id
    public long getId() {
        return this.id;
    }
    public void setId(long id) {
        this.id = id;
    }

    // Nombre
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }

    // Fecha
    public Date getDate() {
        return this.date;
    }
    public void setDate(Date date) {
        this.date = date;
    }

    // Username
    public String getUserName() {
        return this.userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    // Override es usado para devolver un string representativo del objeto
    @Override
    public String toString() {
        return "Person [id=" + id + ", userName=" + userName + ", date=" + date + "]";
    }

}
