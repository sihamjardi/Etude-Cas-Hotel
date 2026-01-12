package org.example.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class GrpcServer {

    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = ServerBuilder.forPort(50051)
                .addService(new ReservationServiceGrpcImpl())
                .build();

        System.out.println("gRPC server started on port 50051");
        server.start();
        server.awaitTermination();
    }
}
