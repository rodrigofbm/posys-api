package br.com.posys.api.domain.model;

import jakarta.persistence.*;

import lombok.Data;
import lombok.EqualsAndHashCode;

import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.domain.AbstractAggregateRoot;

import java.time.OffsetDateTime;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@MappedSuperclass
public class Person extends AbstractAggregateRoot<Person> {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    //private String code;
    private String name;
    private Boolean active;
    private String email;
    private String password;
    private String cpf;

    @Embedded
    private CellPhone cellPhone;

    @Embedded
    private Address address;

    @Column(name = "created_at", nullable = false, columnDefinition = "datetime")
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", columnDefinition = "datetime")
    private OffsetDateTime updatedAt;

    // @PrePersist
    // private void generateRandomCode() {
    //     setCode(UUID.randomUUID().toString());
    // }
}
