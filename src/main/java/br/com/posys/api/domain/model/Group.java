package br.com.posys.api.domain.model;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Entity
@Table(name = "tb_group")
public class Group {
    @EqualsAndHashCode.Include
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private Boolean active;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "tb_group_permission", 
        joinColumns = @JoinColumn(name="group_id"),
        inverseJoinColumns = @JoinColumn(name="permission_id"))
    private List<Permission> permissions = new ArrayList<>();

    @Column(name = "created_at", nullable = false, columnDefinition = "datetime")
    private OffsetDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", columnDefinition = "datetime")
    private OffsetDateTime updatedAt;

    public void removePermission(Permission permission) {
        getPermissions().remove(permission);
    }

    public void addPermission(Permission permission) {
        getPermissions().add(permission);
    }
}
