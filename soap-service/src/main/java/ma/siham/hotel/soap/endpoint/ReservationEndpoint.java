package ma.siham.hotel.soap.endpoint;


import ch.qos.logback.core.net.server.Client;
import ma.siham.hotel.soap.modele.ReservationRequest;
import ma.siham.hotel.soap.modele.ReservationResponse;
import ma.siham.hotel.soap.servce.ReservationService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
public class ReservationEndpoint {

    private static final String NAMESPACE_URI = "http://hotel.com/soap";

    private final ReservationService service;

    public ReservationEndpoint(ReservationService service) {
        this.service = service;
    }

    // Créer une réservation
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ReservationRequest")
    @ResponsePayload
    public ReservationResponse createReservation(@RequestPayload ReservationRequest request) {
        Reservation reservation = new Reservation();
        reservation.setDateDebut(request.getDateDebut());
        reservation.setDateFin(request.getDateFin());
        reservation.setPreferences(request.getPreferences());

        // Créer Client et Chambre simplifiés (id seulement)
        Client client = new Client();
        client.setId(request.getClientId());
        reservation.setClient(client);

        Chambre chambre = new Chambre();
        chambre.setId(request.getChambreId());
        reservation.setChambre(chambre);

        service.createReservation(reservation);

        ReservationResponse response = new ReservationResponse();
        response.setStatus("SUCCESS");
        response.setMessage("Réservation créée avec succès !");
        return response;
    }

    // Obtenir une réservation
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ReservationRequest")
    @ResponsePayload
    public ReservationResponse getReservation(@RequestPayload ReservationRequest request) {
        Optional<Reservation> r = service.getReservationById(request.getId());
        ReservationResponse response = new ReservationResponse();
        if (r.isPresent()) {
            response.setStatus("SUCCESS");
            response.setMessage("Réservation trouvée pour id=" + request.getId());
        } else {
            response.setStatus("FAIL");
            response.setMessage("Réservation non trouvée !");
        }
        return response;
    }

    // Modifier et Supprimer peuvent être créés de la même manière
}
