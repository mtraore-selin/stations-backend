package com.tdf.stations.station;
import com.tdf.stations.geocoding.GeocodingService;
import com.tdf.stations.station.dto.StationRequest;
import com.tdf.stations.station.dto.StationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class StationService {
    private final StationRepository repo;
    private final GeocodingService geocoding;

    @Transactional
    public StationResponse create(StationRequest req) {
        // Normalisation
        String name = trim(req.name());
        String address = trim(req.addressLine());
        String postal = trim(req.postalCode());
        String city = trim(req.city());
        String country = upper(trim(req.country()));

        log.info("Create Station request: name='{}', address='{}, {} {}, {}'",
                name, address, postal, city, country);

        // Pré-check pour UX rapide
        if (repo.existsByAddressLineIgnoreCaseAndPostalCodeIgnoreCaseAndCityIgnoreCaseAndCountryIgnoreCase(
                address, postal, city, country)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cette station existe déjà (adresse/ville/pays identiques).");
        }

        Station s = new Station();
        s.setName(name);
        s.setAddressLine(address);
        s.setPostalCode(postal);
        s.setCity(city);
        s.setCountry(country);

        // Géocodage + logs
        try {
            geocoding.geocode(address, postal, city, country)
                    .ifPresentOrElse(ll -> {
                                s.setLatitude(ll.lat());
                                s.setLongitude(ll.lon());
                                log.info("Geocoding OK: lat={}, lon={}", ll.lat(), ll.lon());
                            },
                            () -> log.warn("Geocoding: no match for '{}', {} {}, {}",
                                    address, postal, city, country)
                    );
        } catch (Exception ex) {
            log.error("Geocoding error for '{}', {} {}, {}", address, postal, city, country, ex);
        }

        try {
            Station saved = repo.save(s);
            log.info("Station created: id={}, name='{}', coords=({}, {})",
                    saved.getId(), saved.getName(), saved.getLatitude(), saved.getLongitude());
            return toResponse(saved);
        } catch (DataIntegrityViolationException ex) {
            // Sécurité supplémentaire si plusieurs requêtes concurrentes
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Cette station existe déjà (adresse/ville/pays identiques).", ex);
        }
    }

    public List<StationResponse> list() {
        return repo.findAll().stream().map(this::toResponse).toList();
    }

    private StationResponse toResponse(Station s) {
        return new StationResponse(
                s.getId(), s.getName(), s.getAddressLine(), s.getPostalCode(),
                s.getCity(), s.getCountry(), s.getLatitude(), s.getLongitude()
        );
    }

    private static String trim(String v) {
        return v == null ? null : v.trim();
    }

    private static String upper(String v) {
        return v == null ? null : v.toUpperCase();
    }

}
