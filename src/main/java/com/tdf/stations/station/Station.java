package com.tdf.stations.station;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "station")
public class Station {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, length=120) private String name;
    @Column(nullable=false, length=160) private String addressLine;
    @Column(nullable=false, length=20) private String postalCode;
    @Column(nullable=false, length=120) private String city;
    @Column(nullable=false, length=2) private String country;
    private Double latitude;
    private Double longitude;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    @PreUpdate public void onUpdate(){ this.updatedAt = LocalDateTime.now(); }
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getName(){return name;} public void setName(String v){this.name=v;}
    public String getAddressLine(){return addressLine;} public void setAddressLine(String v){this.addressLine=v;}
    public String getPostalCode(){return postalCode;} public void setPostalCode(String v){this.postalCode=v;}
    public String getCity(){return city;} public void setCity(String v){this.city=v;}
    public String getCountry(){return country;} public void setCountry(String v){this.country=v;}
    public Double getLatitude(){return latitude;} public void setLatitude(Double v){this.latitude=v;}
    public Double getLongitude(){return longitude;} public void setLongitude(Double v){this.longitude=v;}
    public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){this.createdAt=v;}
    public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime v){this.updatedAt=v;}
}
