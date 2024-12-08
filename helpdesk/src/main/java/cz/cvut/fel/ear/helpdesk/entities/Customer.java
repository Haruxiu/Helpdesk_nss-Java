package cz.cvut.fel.ear.helpdesk.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "customer")
@DiscriminatorValue("customer")
@NamedQueries({
        @NamedQuery(name = "Customer.findByUsername", query = "SELECT c FROM Customer c WHERE c.username = :username")
})
public class Customer extends User {
//    @Id
//    @GeneratedValue(strategy = GenerationType.SEQUENCE)
//    @Column(name = "id", nullable = false)
//    private Long id;

//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;

    @OneToMany(mappedBy = "customer")
    private List<Comment> comments = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Issue> issues = new ArrayList<>();

    @OneToMany(mappedBy = "customer")
    private List<Reaction> reactions = new ArrayList<>();

    public void addReaction(Reaction r){
        reactions.add(r);
    }
    public void addComment(Comment c){
        comments.add(c);
    }
    public void removeComment(Comment c){
        comments.remove(c);
    }
    public void removeReaction(Reaction r){
        reactions.remove(r);
    }
    public void addIssue(Issue i){
        issues.add(i);
    }
    public void removeIssue(Issue i){
        issues.remove(i);
    }

}