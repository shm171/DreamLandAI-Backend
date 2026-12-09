package org.shm171.dreamlandai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="profile")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Profile {
    @OneToOne
    @JoinColumn(name="account_id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Account accountId;
    @Column(name="nickname")
    private String username;
}
