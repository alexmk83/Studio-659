package com.example.mstrasporto.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consegne")
public class Consegna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column( nullable = false)
    private Long prenotazioneId;

    @Column(nullable = false)
    private Long salaId;

    @Column()
    private Long strumentoId;

    @Column(nullable = false, length = 200)
    private String indirizzoDestinazione;

    @Column( nullable = false, length = 30)
    private String stato; // "DA_PARTIRE", "IN_TRANSITO", "CONSEGNATA"

    @Column()
    private LocalDateTime orarioRichiesto;

    @Column()
    private LocalDateTime orarioConsegna;

    public Consegna() {
    }

    public Consegna(Long prenotazioneId, Long salaId, Long strumentoId,
                    String indirizzoDestinazione, LocalDateTime orarioRichiesto) {
        this.prenotazioneId = prenotazioneId;
        this.salaId = salaId;
        this.strumentoId = strumentoId;
        this.indirizzoDestinazione = indirizzoDestinazione;
        this.orarioRichiesto = orarioRichiesto;
        this.stato = "DA_PARTIRE";
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPrenotazioneId() { return prenotazioneId; }
    public void setPrenotazioneId(Long prenotazioneId) { this.prenotazioneId = prenotazioneId; }

    public Long getSalaId() { return salaId; }
    public void setSalaId(Long salaId) { this.salaId = salaId; }

    public Long getStrumentoId() { return strumentoId; }
    public void setStrumentoId(Long strumentoId) { this.strumentoId = strumentoId; }

    public String getIndirizzoDestinazione() { return indirizzoDestinazione; }
    public void setIndirizzoDestinazione(String indirizzoDestinazione) { this.indirizzoDestinazione = indirizzoDestinazione; }

    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }

    public LocalDateTime getOrarioRichiesto() { return orarioRichiesto; }
    public void setOrarioRichiesto(LocalDateTime orarioRichiesto) { this.orarioRichiesto = orarioRichiesto; }

    public LocalDateTime getOrarioConsegna() { return orarioConsegna; }
    public void setOrarioConsegna(LocalDateTime orarioConsegna) { this.orarioConsegna = orarioConsegna; }
}