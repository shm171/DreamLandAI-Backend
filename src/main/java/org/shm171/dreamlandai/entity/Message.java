package org.shm171.dreamlandai.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.shm171.dreamlandai.entity.custom.MessageMetaData;

import java.time.LocalDateTime;

@Entity
@Table(name="message")
@NoArgsConstructor
@AllArgsConstructor
@Getter
public class Message {
    @Id
    private Long id;
    private short role;
    private String content;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private MessageMetaData md;
    private LocalDateTime createdAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="conversation_id")
    private Conversation conversation;
}
