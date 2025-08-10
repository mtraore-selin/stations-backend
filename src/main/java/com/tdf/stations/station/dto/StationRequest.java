package com.tdf.stations.station.dto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record StationRequest(
    @NotBlank String name,
    @NotBlank String addressLine,
    @NotBlank String postalCode,
    @NotBlank String city,
    @NotBlank @Pattern(regexp="^[A-Z]{2}$") String country
) {}
