package com.example.msmagazzino.entity;


import jakarta.persistence.*;
import java.math.BigDecimal;


@Entity
@Table(name = "strumenti")
public class Strumento {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 100)
    private String nome; // es. "Fender Stratocaster"


    @Column(nullable = false, length = 50)
    private String categoria; // es. "Chitarra", "Tastiera", "Microfono"


    @Column(name = "prezzo_noleggio", nullable = false, precision = 8, scale = 2)
    private BigDecimal prezzoNoleggio;


    @Column(name = "quantita_disponibile", nullable = false)
    private Integer quantitaDisponibile;


    @Column(nullable = false)
    private Boolean disponibile = true;


    public Strumento() {
    }


    public Strumento(String nome, String categoria, BigDecimal prezzoNoleggio, Integer quantitaDisponibile) {
        this.nome = nome;
        this.categoria = categoria;
        this.prezzoNoleggio = prezzoNoleggio;
        this.quantitaDisponibile = quantitaDisponibile;
        this.disponibile = quantitaDisponibile > 0;
    }


    // Getter e Setter
    public Long getId() {
        return id;
    }


    public void setId(Long id) {
        this.id = id;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getCategoria() {
        return categoria;
    }


    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }


    public BigDecimal getPrezzoNoleggio() {
        return prezzoNoleggio;
    }


    public void setPrezzoNoleggio(BigDecimal prezzoNoleggio) {
        this.prezzoNoleggio = prezzoNoleggio;
    }


    public Integer getQuantitaDisponibile() {
        return quantitaDisponibile;
    }


    public void setQuantitaDisponibile(Integer quantitaDisponibile) {
        this.quantitaDisponibile = quantitaDisponibile;
    }


    public Boolean getDisponibile() {
        return disponibile;
    }


    public void setDisponibile(Boolean disponibile) {
        this.disponibile = disponibile;
    }
}