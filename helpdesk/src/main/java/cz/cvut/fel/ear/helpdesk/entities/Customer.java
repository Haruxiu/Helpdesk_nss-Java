package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "customer")
@DiscriminatorValue("2")
public class Customer extends User {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(mappedBy = "customer")
    private Set<Comment> comments = new LinkedHashSet<>();

    @OneToMany(mappedBy = "customer")
    private Set<Issue> issues = new LinkedHashSet<>();

    @OneToMany(mappedBy = "customer")
    private Set<Reaction> reactions = new LinkedHashSet<>();

}