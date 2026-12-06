package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/reservations")
public class ReservationController {
    private final IReservationService reservationService;

    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @GetMapping("getReservationById/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @DeleteMapping("deleteReservationById/{id}")
    public void supprimerReservationById(@PathVariable Long id) {
        reservationService.supprimerReservationById(id);
    }

    @GetMapping("/getAllReservations")
    public java.util.List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }
    @GetMapping("/getReservationsDateDebutApres")
    public List<Reservation> getReservationsDateDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDateDebutApres(date);
    }

    @GetMapping("/getReservationsDateFinAvant")
    public List<Reservation> getReservationsDateFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDateFinAvant(date);
    }

    @GetMapping("/getReservationsByClient")
    public List<Reservation> getReservationsByClient(@RequestParam Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }
    @GetMapping("/countReservationsByClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
