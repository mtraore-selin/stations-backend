package com.tdf.stations.station.dto;

public record StationResponse(
    Long id, String name, String addressLine, String postalCode,
    String city, String country, Double latitude, Double longitude
) {}
