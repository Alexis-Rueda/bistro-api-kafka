package com.bistro.reservations.controller;

import com.bistro.reservations.model.Reservation;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReservationMapper {

    ReservationResponse toResponse(Reservation reservation);

    ReservationStatusResponse toStatusResponse(Reservation reservation);
}
