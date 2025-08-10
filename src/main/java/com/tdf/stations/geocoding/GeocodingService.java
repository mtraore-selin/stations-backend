package com.tdf.stations.geocoding;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.core.ParameterizedTypeReference;
import java.util.*;


@Service
public class GeocodingService {
    private final WebClient webClient = WebClient.builder()
        .baseUrl("https://nominatim.openstreetmap.org")
        .defaultHeader(HttpHeaders.USER_AGENT, "stations-app/1.0 (contact@example.com)")
        .build();
    public Optional<LatLng> geocode(String addressLine, String postal, String city, String country) {
        String q = String.format("%s, %s %s, %s", addressLine, postal, city, country);
        try {
            List<Map<String, Object>> list = webClient.get().uri(uriBuilder -> uriBuilder.path("/search")
                    .queryParam("format","json").queryParam("limit","1").queryParam("q", q).build())
                    .retrieve().bodyToMono(new ParameterizedTypeReference<List<Map<String,Object>>>(){}).block();
            if (list==null || list.isEmpty()) return Optional.empty();
            var first = list.get(0);
            double lat = Double.parseDouble((String)first.get("lat"));
            double lon = Double.parseDouble((String)first.get("lon"));
            return Optional.of(new LatLng(lat, lon));
        } catch (Exception e) { return Optional.empty(); }
    }

    public record LatLng(double lat, double lon) {}
}
