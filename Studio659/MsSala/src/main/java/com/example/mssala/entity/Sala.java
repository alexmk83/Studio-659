package com.example.mssala.entity;

import jakarta.persistence.*;
import java.math.BigDecimal; //usiamo BigDecimal invece di float/double perche fanno degli errori sugli arrotondamenti e per i prezzi non sono il massimo

@Entity
@Table(name = "sale")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false, length = 100)
    private String sede; // es. "Torino - San Salvario"

    @Column(nullable = false, length = 200)
    private String indirizzo;

    @Column(nullable = false)
    private Integer metraturaMq;

    @Column(nullable = false)
    private Integer capienzaMax;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal prezzoOrario;

    @Column(nullable = false)
    private Boolean registrazioneDisponibile = false;

    @Column(length = 500)
    private String descrizione; // es. attrezzatura fissa già presente nella sala

    @Column(nullable = false)
    private Boolean attiva = true; // utile per disattivarla temporaneamente (manutenzione/pulizia)

    // Costruttore vuoto obbligatorio per JPA
    public Sala() {
    }

    public Sala(String nome, String sede, String indirizzo, Integer metraturaMq,
                Integer capienzaMax, BigDecimal prezzoOrario,
                Boolean registrazioneDisponibile, String descrizione) {
        this.nome = nome;
        this.sede = sede;
        this.indirizzo = indirizzo;
        this.metraturaMq = metraturaMq;
        this.capienzaMax = capienzaMax;
        this.prezzoOrario = prezzoOrario;
        this.registrazioneDisponibile = registrazioneDisponibile;
        this.descrizione = descrizione;
        this.attiva = true;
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

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public String getIndirizzo() {
        return indirizzo;
    }

    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    public Integer getMetraturaMq() {
        return metraturaMq;
    }

    public void setMetraturaMq(Integer metraturaMq) {
        this.metraturaMq = metraturaMq;
    }

    public Integer getCapienzaMax() {
        return capienzaMax;
    }

    public void setCapienzaMax(Integer capienzaMax) {
        this.capienzaMax = capienzaMax;
    }

    public BigDecimal getPrezzoOrario() {
        return prezzoOrario;
    }

    public void setPrezzoOrario(BigDecimal prezzoOrario) {
        this.prezzoOrario = prezzoOrario;
    }

    public Boolean getRegistrazioneDisponibile() {
        return registrazioneDisponibile;
    }

    public void setRegistrazioneDisponibile(Boolean registrazioneDisponibile) {
        this.registrazioneDisponibile = registrazioneDisponibile;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Boolean getAttiva() {
        return attiva;
    }

    public void setAttiva(Boolean attiva) {
        this.attiva = attiva;
    }
}