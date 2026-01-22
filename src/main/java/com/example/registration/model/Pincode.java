package com.example.registration.model;

import jakarta.persistence.*;

@Entity
@Table(name = "pincodes")
public class Pincode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String pincode;

    @ManyToOne
    @JoinColumn(name = "city_id")
    private City city;

    @ManyToOne
    @JoinColumn(name = "state_id")
    private State state;

    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;

    public Pincode() {}
    public Pincode(String pincode, City city, State state, Country country) {
        this.pincode = pincode;
        this.city = city;
        this.state = state;
        this.country = country;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public City getCity() { return city; }
    public void setCity(City city) { this.city = city; }
    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    public Country getCountry() { return country; }
    public void setCountry(Country country) { this.country = country; }
}
