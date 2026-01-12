package ma.siham.hotel.soap.servce;

import ma.siham.hotel.modele.Reservation;
import ma.siham.hotel.repostory.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    private final ReservationRepository repository;

    public ReservationService(ReservationRepository repository) {
        this.repository = repository;
    }

    public Reservation createReservation(Reservation reservation) {
        return repository.save(reservation);
    }

    public List<Reservation> getAllReservations() {
        return repository.findAll();
    }

    public Optional<Reservation> getReservationById(Integer id) {
        return repository.findById(id);
    }

    public Reservation updateReservation(Reservation reservation) {
        return repository.save(reservation);
    }

    public void deleteReservation(Integer id) {
        repository.deleteById(id);
    }
}
