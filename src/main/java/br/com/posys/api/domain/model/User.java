package br.com.posys.api.domain.model;

import jakarta.persistence.*;

import lombok.Data;
import lombok.EqualsAndHashCode;

import br.com.posys.api.domain.event.UserCreatedEvent;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Data
@EqualsAndHashCode(callSuper = false)
@Entity
@Table(name = "tb_user")
public class User extends Person implements UserDetails {
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "tb_person_group",
            joinColumns =  @JoinColumn(name="user_id"),
            inverseJoinColumns = @JoinColumn(name="group_id"))
    private List<Group> groups = new ArrayList<>();

    public void addGroup(Group group) {
        getGroups().add(group);
    }

    public void removeGroup(Group group) {
        getGroups().remove(group);
    }

    public void sendUserCreatedEvent() {
        registerEvent(new UserCreatedEvent(this));
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return getGroups().stream()
            .flatMap(x -> x.getPermissions().stream())
            .map(x -> x.getName())
            .map(x -> new SimpleGrantedAuthority("ROLE_".concat(x)))
            .collect(Collectors.toList());
    }

    @Override
    public String getUsername() {
        return getEmail();
    }

    @Override
    public boolean isAccountNonExpired() {
        return getActive();
    }

    @Override
    public boolean isAccountNonLocked() {
        return getActive();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return getActive();
    }

    @Override
    public boolean isEnabled() {
        return getActive();
    }
}
