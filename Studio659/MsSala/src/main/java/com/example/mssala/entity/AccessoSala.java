package com.example.mssala.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "accessi_sale")
public class AccessoSala {

    @EmbeddedId
    private AccessoSalaId id;

    @Column(nullable = false, length = 6)
    private String codiceAccesso;

    @Column(nullable = false)
    private LocalDateTime dataOraInizio;

    @Column(nullable = false)
    private LocalDateTime dataOraFine;

    public AccessoSala() {
    }

    public AccessoSala(Long prenotazioneId, Long salaId, String codiceAccesso,
                       LocalDateTime dataOraInizio, LocalDateTime dataOraFine) {
        this.id = new AccessoSalaId(prenotazioneId, salaId);
        this.codiceAccesso = codiceAccesso;
        this.dataOraInizio = dataOraInizio;
        this.dataOraFine = dataOraFine;
    }

    public AccessoSalaId getId() { return id; }
    public void setId(AccessoSalaId id) { this.id = id; }

    public String getCodiceAccesso() { return codiceAccesso; }
    public void setCodiceAccesso(String codiceAccesso) { this.codiceAccesso = codiceAccesso; }

    public LocalDateTime getDataOraInizio() { return dataOraInizio; }
    public void setDataOraInizio(LocalDateTime dataOraInizio) { this.dataOraInizio = dataOraInizio; }

    public LocalDateTime getDataOraFine() { return dataOraFine; }
    public void setDataOraFine(LocalDateTime dataOraFine) { this.dataOraFine = dataOraFine; }
}