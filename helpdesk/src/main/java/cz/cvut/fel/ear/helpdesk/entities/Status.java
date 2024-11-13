package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "status")
public class Status {
    @Id
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "color", nullable = false, length = 50)
    private String color;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "progress", nullable = false)
    private Integer progress;

}