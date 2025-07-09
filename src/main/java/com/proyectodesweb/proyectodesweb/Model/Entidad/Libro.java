package com.proyectodesweb.proyectodesweb.Model.Entidad;

import java.io.Serializable;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="libros")

public class Libro implements Serializable{
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)

    @Column(name="id_libro")
    private Long id;

    @Column(name = "l_title")
    private String titulo;

    @Column(name="l_autor")
    private String autor;

    @Column(name="l_editorial")
    private String editorial;

    @Column(name="l_year")
    private Long año;

    @Column(name = "l_stock")
    private Long stock;

    @Column(name = "l_price")
    private double price;

    @ManyToOne
    @JoinColumn(name="id_Categoria")
    Categoria categoria;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public Long getAño() {
        return año;
    }

    public void setAño(Long año) {
        this.año = año;
    }

    public Long getStock() {
        return stock;
    }

    public void setStock(Long stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
