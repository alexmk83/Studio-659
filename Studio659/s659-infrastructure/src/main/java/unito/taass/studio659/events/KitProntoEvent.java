package unito.taass.studio659.events;

import java.util.List;

public record KitProntoEvent(
        Long prenotazioneId,
        Long salaId,
        List<Long> strumentiIds
) {}
