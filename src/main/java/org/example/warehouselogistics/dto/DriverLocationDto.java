package org.example.warehouselogistics.dto;

public class DriverLocationDto {
    private Long id;
    private String fullName;
    private Double currentLat;
    private Double currentLng;
    private String status;
    private Integer score;

    public DriverLocationDto(Long id, String fullName, Double currentLat, Double currentLng, String status, Integer score) {
        this.id = id;
        this.fullName = fullName;
        this.currentLat = currentLat;
        this.currentLng = currentLng;
        this.status = status;
        this.score = score;
    }

    public Long getId() { return id; }
    public String getFullName() { return fullName; }
    public Double getCurrentLat() { return currentLat; }
    public Double getCurrentLng() { return currentLng; }
    public String getStatus() { return status; }
    public Integer getScore() { return score; }

    public void setId(Long id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setCurrentLat(Double currentLat) { this.currentLat = currentLat; }
    public void setCurrentLng(Double currentLng) { this.currentLng = currentLng; }
    public void setStatus(String status) { this.status = status; }
    public void setScore(Integer score) { this.score = score; }
}
