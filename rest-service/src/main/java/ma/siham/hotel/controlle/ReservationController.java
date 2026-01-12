package ma.siham.hotel.controlle;
import ma.siham.hotel.modele.Reservation;
import ma.siham.hotel.servce.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    // Créer une réservation
    @PostMapping
    public Reservation create(@RequestBody Reservation reservation) {
        return service.createReservation(reservation);
    }

    // Lister toutes les réservations
    @GetMapping
    public List<Reservation> all() {
        return service.getAllReservations();
    }

    // Obtenir une réservation par ID
    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getById(@PathVariable Integer id) {
        return service.getReservationById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Modifier une réservation
    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable Integer id, @RequestBody Reservation reservation) {
        return service.getReservationById(id)
                .map(r -> {
                    reservation.setId(id);
                    return ResponseEntity.ok(service.updateReservation(reservation));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Supprimer une réservation
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }
}
