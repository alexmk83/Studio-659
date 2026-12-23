package unito.taass.studio659;

import java.util.List;

public record KitProntoEvent(
        Long prenotazioneId,
        Long salaId,
        List<Long> strumentiIds
) {}
