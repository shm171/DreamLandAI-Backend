package org.shm171.dreamlandai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name="account")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Account {
    @Column(name="id")
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name="email")
    private String email;
    @Column(name="password")
    private String password;
    @Column(name="created_at")
    private LocalDateTime createTime;
    @Column(name="updated_at")
    private LocalDateTime updateTime;

}
