package org.example.grpc;

import io.grpc.stub.StreamObserver;
import java.util.ArrayList;
import java.util.List;

public class ReservationServiceGrpcImpl extends ReservationServiceGrpc.ReservationServiceImplBase {

    // Stockage temporaire en mémoire pour l'exemple
    private final List<ReservationProto.ReservationRequest> reservations = new ArrayList<>();

    @Override
    public void createReservation(ReservationProto.ReservationRequest request,
                                  StreamObserver<ReservationProto.ReservationResponse> responseObserver) {
        reservations.add(request);
        ReservationProto.ReservationResponse response = ReservationProto.ReservationResponse.newBuilder()
                .setSuccess(true)
                .setMessage("Réservation créée avec succès")
                .setReservation(request)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void getReservation(ReservationProto.ReservationIdRequest request,
                               StreamObserver<ReservationProto.ReservationResponse> responseObserver) {
        ReservationProto.ReservationRequest res = reservations.stream()
                .filter(r -> r.getId() == request.getId())
                .findFirst()
                .orElse(null);

        ReservationProto.ReservationResponse response;
        if (res != null) {
            response = ReservationProto.ReservationResponse.newBuilder()
                    .setSuccess(true)
                    .setMessage("Réservation trouvée")
                    .setReservation(res)
                    .build();
        } else {
            response = ReservationProto.ReservationResponse.newBuilder()
                    .setSuccess(false)
                    .setMessage("Réservation non trouvée")
                    .build();
        }
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void updateReservation(ReservationProto.ReservationRequest request,
                                  StreamObserver<ReservationProto.ReservationResponse> responseObserver) {
        reservations.removeIf(r -> r.getId() == request.getId());
        reservations.add(request);

        ReservationProto.ReservationResponse response = ReservationProto.ReservationResponse.newBuilder()
                .setSuccess(true)
                .setMessage("Réservation mise à jour")
                .setReservation(request)
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void deleteReservation(ReservationProto.ReservationIdRequest request,
                                  StreamObserver<ReservationProto.ReservationResponse> responseObserver) {
        boolean removed = reservations.removeIf(r -> r.getId() == request.getId());

        ReservationProto.ReservationResponse response = ReservationProto.ReservationResponse.newBuilder()
                .setSuccess(removed)
                .setMessage(removed ? "Réservation supprimée" : "Réservation non trouvée")
                .build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
