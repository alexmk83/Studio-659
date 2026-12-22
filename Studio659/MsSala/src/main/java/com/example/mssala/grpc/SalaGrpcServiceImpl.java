package com.example.mssala.grpc;

import com.example.grpc.sala.SalaGrpcServiceGrpc;
import com.example.grpc.sala.VerificaSalaRequest;
import com.example.grpc.sala.VerificaSalaResponse;
import com.example.mssala.entity.Sala;
import com.example.mssala.repository.SalaRepository;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class SalaGrpcServiceImpl extends SalaGrpcServiceGrpc.SalaGrpcServiceImplBase {

    private final SalaRepository salaRepository;

    public SalaGrpcServiceImpl(SalaRepository salaRepository) {
        this.salaRepository = salaRepository;
    }

    @Override
    public void verificaDisponibilitaSala(VerificaSalaRequest request,
                                          StreamObserver<VerificaSalaResponse> responseObserver) {
        var salaOpt = salaRepository.findById(request.getSalaId());

        VerificaSalaResponse.Builder responseBuilder = VerificaSalaResponse.newBuilder();
        if (salaOpt.isPresent()) {
            Sala sala = salaOpt.get();
            // Adatta i getter in base ai nomi reali dei campi della tua entity Sala
            responseBuilder
                    .setDisponibile(true)
                    .setNomeSala(sala.getNome())
                    .setMessaggio("Sala disponibile");
        } else {
            responseBuilder
                    .setDisponibile(false)
                    .setMessaggio("Sala non trovata");
        }

        responseObserver.onNext(responseBuilder.build());
        responseObserver.onCompleted();
    }
}