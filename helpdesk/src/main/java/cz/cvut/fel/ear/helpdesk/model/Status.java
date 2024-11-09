package cz.cvut.fel.ear.helpdesk.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "\"Status\"")
public class Status {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "color", nullable = false, length = 50)
    private String color;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "progress", nullable = false)
    private Integer progress;

}