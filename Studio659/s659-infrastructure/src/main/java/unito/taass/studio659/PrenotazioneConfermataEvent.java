package unito.taass.studio659;

import java.util.List;

public record PrenotazioneConfermataEvent(
        Long prenotazioneId,
        Long salaId,
        List<Long> strumentiIds,
        String inizio,
        String fine
) {}