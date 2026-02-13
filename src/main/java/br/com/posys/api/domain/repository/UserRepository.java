package br.com.posys.api.domain.repository;

import br.com.posys.api.domain.model.CellPhone;
import br.com.posys.api.domain.model.User;

import java.util.Optional;

public interface UserRepository extends CustomJpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByCellPhone(CellPhone cellPhone);
    Optional<User> findByCpf(String cpf);
}
