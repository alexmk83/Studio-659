package com.example.msprenotazione.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "prenotazioni")
public class Prenotazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long salaId; // ID della sala nel microservizio MsSala

    @Column(nullable = false)
    private Long utenteId; // ID del cliente/musicista nel microservizio MsLogin

    @Column(nullable = false)
    private LocalDateTime dataOraInizio;

    @Column(nullable = false)
    private LocalDateTime dataOraFine;

    @Column(nullable = false, precision = 8, scale = 2)
    private BigDecimal prezzoTotale;

    @Column(nullable = false, length = 30)
    private String stato = "CONFERMATA"; // es. "IN_ATTESA", "CONFERMATA", "ANNULLATA"

    @Column(length = 6)
    private String codiceAccesso;

    @Column(length = 500)
    private String note; // es. richieste particolari o strumenti aggiuntivi

    @Column(length = 200)
    private String indirizzoDestinazione;

    // Costruttore vuoto obbligatorio per JPA
    public Prenotazione() {
    }

    @ElementCollection
    @CollectionTable(
            name = "prenotazione_strumenti",
            joinColumns = @JoinColumn(name = "prenotazione_id")
    )
    @Column(name = "strumento_id", nullable = false)
    private List<Long> strumentiIds = new ArrayList<>();


    public Prenotazione(Long salaId, Long utenteId, LocalDateTime dataOraInizio,
                        LocalDateTime dataOraFine, BigDecimal prezzoTotale, String note) {
        this.salaId = salaId;
        this.utenteId = utenteId;
        this.dataOraInizio = dataOraInizio;
        this.dataOraFine = dataOraFine;
        this.prezzoTotale = prezzoTotale;
        this.stato = "CONFERMATA";
        this.note = note;
    }
    public List<Long> getStrumentiIds() {
        return strumentiIds;
    }

    public void setStrumentiIds(List<Long> strumentiIds) {
        this.strumentiIds = strumentiIds;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getSalaId() {
        return salaId;
    }

    public void setSalaId(Long salaId) {
        this.salaId = salaId;
    }

    public Long getUtenteId() {
        return utenteId;
    }

    public void setUtenteId(Long utenteId) {
        this.utenteId = utenteId;
    }

    public LocalDateTime getDataOraInizio() {
        return dataOraInizio;
    }

    public void setDataOraInizio(LocalDateTime dataOraInizio) {
        this.dataOraInizio = dataOraInizio;
    }

    public LocalDateTime getDataOraFine() {
        return dataOraFine;
    }

    public void setDataOraFine(LocalDateTime dataOraFine) {
        this.dataOraFine = dataOraFine;
    }

    public BigDecimal getPrezzoTotale() {
        return prezzoTotale;
    }

    public void setPrezzoTotale(BigDecimal prezzoTotale) {
        this.prezzoTotale = prezzoTotale;
    }

    public String getStato() {
        return stato;
    }

    public void setStato(String stato) {
        this.stato = stato;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getCodiceAccesso() { return codiceAccesso; }

    public void setCodiceAccesso(String codiceAccesso) { this.codiceAccesso = codiceAccesso; }

    public String getIndirizzoDestinazione() {
        return indirizzoDestinazione;
    }

    public void setIndirizzoDestinazione(String indirizzoDestinazione) {
        this.indirizzoDestinazione = indirizzoDestinazione;
    }
}