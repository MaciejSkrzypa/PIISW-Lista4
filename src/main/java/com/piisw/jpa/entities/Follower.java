package com.piisw.jpa.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedSubgraph;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NamedEntityGraph(
        name = "Follower.comments.event",
        attributeNodes = @NamedAttributeNode(value = "comments", subgraph = "comments-with-event"),
        subgraphs = @NamedSubgraph(name = "comments-with-event", attributeNodes = @NamedAttributeNode("event")))
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Follower {

    @Id
    @SequenceGenerator(name = "FOLLOWER_ID_GENERATOR", sequenceName = "FOLLOWER_SEQ", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "FOLLOWER_ID_GENERATOR")
    private Long id;

    @Column(nullable = false, length = 30)
    private String userId;

    @Column(nullable = false)
    private LocalDateTime subscriptionDate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SERVER_ID", nullable = false)
    private Server server;

    @OneToMany(mappedBy = "follower", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Comment> comments = new ArrayList<>();

    public Follower(String userId, LocalDateTime subscriptionDate, Server server) {
        this.userId = userId;
        this.subscriptionDate = subscriptionDate;
        this.server = server;
    }
}
