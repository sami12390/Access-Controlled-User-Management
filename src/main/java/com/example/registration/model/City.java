package com.example.registration.model;

import jakarta.persistence.*;

@Entity
@Table(name = "cities")
public class City {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "city_name", nullable = false)
    private String cityName;

    @ManyToOne
    @JoinColumn(name = "state_id")
    private State state;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;

    public City() {}
    public City(String cityName, State state, Country country) {
        this.cityName = cityName;
        this.state = state;
        this.country = country;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCityName() { return cityName; }
    public void setCityName(String cityName) { this.cityName = cityName; }
    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    public Country getCountry() { return country; }
    public void setCountry(Country country) { this.country = country; }
}
