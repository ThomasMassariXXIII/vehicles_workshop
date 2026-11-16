package it.itsincom.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "owner")
@Getter
@Setter
public class Owner {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "first_name", nullable = false, columnDefinition = "TEXT")
    private String firstName;

    @Column(name = "last_name", nullable = false, columnDefinition = "TEXT")
    private String lastName;

    @Column(name = "tax_code", nullable = false, columnDefinition = "TEXT")
    private String taxCode;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL)
    private List<Vehicle> vehicles = new ArrayList<>();

    public Owner() {}
}
