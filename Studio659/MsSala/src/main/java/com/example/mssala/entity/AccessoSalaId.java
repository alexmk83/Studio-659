package com.example.mssala.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class AccessoSalaId implements Serializable {

    @Column(nullable = false)
    private Long prenotazioneId;

    @Column(nullable = false)
    private Long salaId;

    public AccessoSalaId() {
    }

    public AccessoSalaId(Long prenotazioneId, Long salaId) {
        this.prenotazioneId = prenotazioneId;
        this.salaId = salaId;
    }

    public Long getPrenotazioneId() { return prenotazioneId; }
    public void setPrenotazioneId(Long prenotazioneId) { this.prenotazioneId = prenotazioneId; }

    public Long getSalaId() { return salaId; }
    public void setSalaId(Long salaId) { this.salaId = salaId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AccessoSalaId that)) return false;
        return Objects.equals(prenotazioneId, that.prenotazioneId) &&
                Objects.equals(salaId, that.salaId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(prenotazioneId, salaId);
    }
}