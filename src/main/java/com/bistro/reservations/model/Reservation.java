package com.bistro.reservations.model;

import com.bistro.reservations.eventstore.ReservationEvent;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
public class Reservation {

    private Long id;
    private String reservationCode;
    private String customerName;
    private String customerEmail;
    private LocalDateTime reservationTime;
    private Integer partySize;
    private ReservationStatus status;
    private Long assignedTableId;
    private String tableNumber;

    private void apply(ReservationEvent event) {

        switch (event) {
            case ReservationEvent.Created e -> {
                this.id = e.reservationId();
                this.reservationCode = e.reservationCode();
                this.customerName = e.customerName();
                this.customerEmail = e.customerEmail();
                this.reservationTime = e.reservationTime();
                this.partySize = e.partySize();
                this.status = ReservationStatus.PENDING;
            }
            case ReservationEvent.Confirmed e -> {
                this.assignedTableId = e.tableId();
                this.tableNumber = e.tableNumber();
                this.status = ReservationStatus.CONFIRMED;
            }
            case ReservationEvent.Rejected e -> {
                this.status = ReservationStatus.REJECTED;
            }
            case ReservationEvent.Cancelled ignored -> {
                this.status = ReservationStatus.CANCELLED;
            }
        }

    }

    public static Reservation rebuild(List<ReservationEvent> events) {
        Reservation reservation = new Reservation();
        events.forEach(reservation::apply);
        return reservation;
    }

}
