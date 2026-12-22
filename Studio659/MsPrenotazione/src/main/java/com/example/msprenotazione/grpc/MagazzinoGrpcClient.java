package com.example.msprenotazione.grpc;

import com.example.grpc.magazzino.MagazzinoGrpcServiceGrpc;
import com.example.grpc.magazzino.RiservaStrumentiRequest;
import com.example.grpc.magazzino.RiservaStrumentiResponse;
import net.devh.boot.grpc.client.inject.GrpcClient;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MagazzinoGrpcClient {

    @GrpcClient("magazzino-service")
    private MagazzinoGrpcServiceGrpc.MagazzinoGrpcServiceBlockingStub magazzinoStub;

    public RiservaStrumentiResponse riservaStrumenti(Long prenotazioneId, List<Long> strumentiIds, String inizio, String fine) {
        RiservaStrumentiRequest request = RiservaStrumentiRequest.newBuilder()
                .setPrenotazioneId(prenotazioneId)
                .addAllStrumentiIds(strumentiIds)
                .setDataOraInizio(inizio)
                .setDataOraFine(fine)
                .build();
        return magazzinoStub.riservaStrumenti(request);
    }
}