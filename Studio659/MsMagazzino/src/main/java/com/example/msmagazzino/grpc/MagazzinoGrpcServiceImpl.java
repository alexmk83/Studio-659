package com.example.msmagazzino.grpc;

import com.example.grpc.magazzino.MagazzinoGrpcServiceGrpc;
import com.example.grpc.magazzino.RiservaStrumentiRequest;
import com.example.grpc.magazzino.RiservaStrumentiResponse;
import com.example.msmagazzino.entity.Strumento;
import com.example.msmagazzino.repository.MagazzinoRepository;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@GrpcService
public class MagazzinoGrpcServiceImpl extends MagazzinoGrpcServiceGrpc.MagazzinoGrpcServiceImplBase {

    private final MagazzinoRepository magazzinoRepository;

    public MagazzinoGrpcServiceImpl(MagazzinoRepository magazzinoRepository) {
        this.magazzinoRepository = magazzinoRepository;
    }

    @Override
    public void riservaStrumenti(RiservaStrumentiRequest request,
                                 StreamObserver<RiservaStrumentiResponse> responseObserver) {
        List<Long> nonDisponibili = new ArrayList<>();
        double prezzoTotale = 0.0;

        for (Long id : request.getStrumentiIdsList()) {
            Optional<Strumento> opt = magazzinoRepository.findById(id);

            // Adatta getDisponibile() / isDisponibile() e getPrezzo() ai nomi reali della tua entity Strumento
            if (opt.isPresent() && Boolean.TRUE.equals(opt.get().getDisponibile())) {
                Strumento s = opt.get();
                // Se hai un campo prezzo nella tua entity, sommali qui:
                // prezzoTotale += s.getPrezzo().doubleValue();
            } else {
                nonDisponibili.add(id);
            }
        }

        boolean tuttiDisponibili = nonDisponibili.isEmpty();

        RiservaStrumentiResponse response = RiservaStrumentiResponse.newBuilder()
                .setTuttiDisponibili(tuttiDisponibili)
                .addAllStrumentiNonDisponibili(nonDisponibili)
                .setPrezzoTotaleStrumenti(prezzoTotale)
                .setMessaggio(tuttiDisponibili
                        ? "Tutti gli strumenti sono disponibili"
                        : "Alcuni strumenti non sono disponibili o non esistono")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}