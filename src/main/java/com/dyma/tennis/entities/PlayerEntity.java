package com.dyma.tennis.entities;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "player", schema = "public")
public class PlayerEntity {
    // ATTRIBUTES
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "last_name", length = 50, nullable = false)
    private String lastName;

    @Column(name = "first_name", length = 50, nullable = false)
    private String firstName;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name = "points", nullable = false)
    private Integer points;

    @Column(name = "`rank`", nullable = false)
    private Integer rank;
    // ===========================================================================

    // CONSTRUCTORS
    public PlayerEntity() {}

    public PlayerEntity(String lastName, String firstName, LocalDate birthDate, int points, int rank) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.points = points;
        this.rank = rank;
    }

    public PlayerEntity(Long id, String lastName, String firstName, LocalDate birthDate, int points, int rank) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.points = points;
        this.rank = rank;
    }
    // ===========================================================================

    // GETTERS / SETTERS
    // last name
    public String getLastName() {
        return this.lastName;
    }

    // first name
    public String getFirstName() {
        return this.firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    // birth date
    public LocalDate getBirthDate() {
        return this.birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    // points
    public int getPoints() {
        return this.points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    // rank
    public int getRank() {
        return this.rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
    // ===========================================================================
}
