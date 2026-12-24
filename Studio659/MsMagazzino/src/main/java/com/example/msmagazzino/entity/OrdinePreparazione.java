package com.example.msmagazzino.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ordini_preparazione")
public class OrdinePreparazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long prenotazioneId;

    @Column(nullable = false)
    private Long salaId; // forse da togliere

    @ElementCollection
    @CollectionTable(
            name = "ordine_strumenti",
            joinColumns = @JoinColumn(name = "ordine_id")
    )
    @Column(nullable = false)
    private List<Long> strumentiIds = new ArrayList<>();

    @Column(nullable = false, length = 30)
    private String stato = "DA_PREPARARE"; // "DA_PREPARARE", "IN_PREPARAZIONE", "PRONTA"

    @Column(length = 200)
    private String indirizzoDestinazione;

    public OrdinePreparazione() {
    }

    public OrdinePreparazione(Long prenotazioneId, Long salaId, List<Long> strumentiIds, String indirizzoDestinazione) {
        this.prenotazioneId = prenotazioneId;
        this.salaId = salaId;
        this.strumentiIds = strumentiIds;
        this.indirizzoDestinazione = indirizzoDestinazione;
        this.stato = "DA_PREPARARE";
    }

    // Getter e Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getPrenotazioneId() { return prenotazioneId; }
    public void setPrenotazioneId(Long prenotazioneId) { this.prenotazioneId = prenotazioneId; }

    public Long getSalaId() { return salaId; }
    public void setSalaId(Long salaId) { this.salaId = salaId; }

    public List<Long> getStrumentiIds() { return strumentiIds; }
    public void setStrumentiIds(List<Long> strumentiIds) { this.strumentiIds = strumentiIds; }

    public String getStato() { return stato; }
    public void setStato(String stato) { this.stato = stato; }

    public String getIndirizzoDestinazione() { return indirizzoDestinazione; }
    public void setIndirizzoDestinazione(String indirizzoDestinazione) { this.indirizzoDestinazione = indirizzoDestinazione; }
}