package com.tdf.stations.station;
import com.tdf.stations.station.dto.StationRequest;
import com.tdf.stations.station.dto.StationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController @RequestMapping("/api/v1/stations")
@RequiredArgsConstructor
public class StationController {
    private final StationService service;

    @PostMapping
    public ResponseEntity<StationResponse> create(@Valid @RequestBody StationRequest req){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(req));
    }
    @GetMapping
    public List<StationResponse> list(){ return service.list(); }
}
