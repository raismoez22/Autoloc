package tn.esprit.autolocapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;
import tn.esprit.autolocapi.service.IReservationService;

import java.time.LocalDate;
import java.util.List;

@RestController
@AllArgsConstructor
public class ReservationController {
    private final IReservationService reservationService;

    @PostMapping("/reservations/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }

    @PutMapping("/reservations/modifierReservation")
    public Reservation modifierReservation(@RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }

    @GetMapping("/reservations/getReservationById/{id}")
    public Reservation getReservationById(@PathVariable Long id) {
        return reservationService.getReservationById(id);
    }

    @DeleteMapping("/reservations/deleteReservationById/{id}")
    public void supprimerReservationById(@PathVariable Long id) {
        reservationService.supprimerReservationById(id);
    }

    @GetMapping("/reservations/getAllReservations")
    public List<Reservation> getAllReservations() {
        return reservationService.getAllReservations();
    }

    @GetMapping("/reservations/getReservationsDateDebutApres")
    public List<Reservation> getReservationsDateDebutApres(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDateDebutApres(date);
    }

    @GetMapping("/reservations/getReservationsDateFinAvant")
    public List<Reservation> getReservationsDateFinAvant(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return reservationService.getReservationsDateFinAvant(date);
    }

    @GetMapping("/reservations/getReservationsByClient")
    public List<Reservation> getReservationsByClient(@RequestParam Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    @GetMapping("/reservations/countReservationsByClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }


    @GetMapping("/api/reservations")
    public List<ReservationResponseDto> getAllReservationsDto() {
        return reservationService.getAllReservationsDto();
    }

    @GetMapping("/api/reservations/client/{idClient}")
    public List<ReservationResponseDto> getReservationsDtoByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsDtoByClient(idClient);
    }
}