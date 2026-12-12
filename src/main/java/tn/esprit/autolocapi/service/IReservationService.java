package tn.esprit.autolocapi.service;

import tn.esprit.autolocapi.domain.Reservation;
import tn.esprit.autolocapi.dto.ReservationResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface IReservationService {
    public Reservation ajouterReservation(Reservation reservation);
    public Reservation modifierReservation(Reservation reservation);
    public Reservation getReservationById(Long id);
    public void supprimerReservationById(Long id);
    List<Reservation> getAllReservations();
    List<Reservation> getReservationsDateDebutApres(LocalDate date);
    List<Reservation> getReservationsDateFinAvant(LocalDate date);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countReservationsByClient();
    List<ReservationResponseDto> getAllReservationsDto();
    List<ReservationResponseDto> getReservationsDtoByClient(Long idClient);
}
