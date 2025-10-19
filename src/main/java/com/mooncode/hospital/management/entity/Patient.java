package com.mooncode.hospital.management.entity;

import com.mooncode.hospital.management.entity.type.BloodGroups;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.lang.annotation.ElementType;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@ToString
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name = "patients",
        uniqueConstraints = {
                @UniqueConstraint(name="birthday_email_unique",columnNames={"birthdate","email"})
        },
        indexes={
                 @Index(name="birthday_index",columnList="birthdate")
        }
)

public class Patient {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private long ID;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private LocalDate birthdate;
    @Column(unique = true , nullable = false)
    private String email;
    @Column(nullable = false)
    private String gender;

    @Enumerated(value=EnumType.STRING)
    @Column(columnDefinition = "VARCHAR(10) DEFAULT 'O_POS'")
    private BloodGroups bloodGroups;

    @Column(nullable = false ,columnDefinition = "TINYINT(1) DEFAULT 1")
    private byte isActive=1;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime created_at;

    @UpdateTimestamp
    private LocalDateTime updated_at;
}
