package com.tdf.stations.station; import org.springframework.data.jpa.repository.JpaRepository;

public interface StationRepository extends JpaRepository<Station, Long> {
    boolean existsByAddressLineIgnoreCaseAndPostalCodeIgnoreCaseAndCityIgnoreCaseAndCountryIgnoreCase(
            String addressLine, String postalCode, String city, String country);
}
