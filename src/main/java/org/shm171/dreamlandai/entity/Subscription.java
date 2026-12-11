package org.shm171.dreamlandai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Table(name="subscription")
public class Subscription {
    @Id
    @Column(name="account_id")
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name="account_id")
    private Account accountId;
    @Column(name="plan")
    private Byte plan;
    @Column(name="monthly_quota")
    private Long monthlyQuota;
    @Column(name="monthly_used")
    private Long monthlyUsed;
    @Column(name="five_hour_quota")
    private Long fiveHoursQuota;
    @Column(name="five_hour_used")
    private Long fiveHoursUsed;
    @Column(name="expires_at")
    private LocalDateTime expiresAt;
    @Column(name="monthly_reset_at")
    private LocalDateTime monthlyResetAt;
    @Column(name="five_hour_reset_at")
    private LocalDateTime fiveHoursResetAt;
}
