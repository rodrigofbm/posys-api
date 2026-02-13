package br.com.posys.api.service;

import java.util.List;

import br.com.posys.api.domain.exception.BadRequestException;
import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.CellPhone;
import br.com.posys.api.domain.model.User;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.posys.api.domain.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public List<User> list() {
        return repository.findAll();
    }

    public User findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(String.format("Usuário de código %d não encontrado", id)));
    }

    public User findByEmail(String email) {
        return repository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException(String.format("Usuário de email %s não encontrado", email)));
    }

    @Transactional
    public User save (User user) {
        try {
            user.sendUserCreatedEvent();
            return repository.save(user);
        } catch(DataIntegrityViolationException e) {
            var message = "Ocorreu um erro inesperado";
            if(e.getMessage().contains("tb_user_email_key")) message = "E-mail já cadastrado";
            if(e.getMessage().contains("tb_user_cpf_key")) message = "CPF já cadastrado";
            if(e.getMessage().contains("user_unique_cell_phone")) message = "Celular já cadastrado";
            throw new EntityNotFoundException(message);
        }
    }

    @Transactional
    public User update(User user) {
        repository.detach(user);
        var userByEmail = repository.findByEmail(user.getEmail());
        var userByCpf = repository.findByCpf(user.getCpf());
        var userByCellPhone = repository.findByCellPhone(user.getCellPhone());

        if(userByEmail.isPresent() && user.getId() != userByEmail.get().getId()) {
            throw new BadRequestException("E-mail já cadastrado");
        }
        if(userByCpf.isPresent() && user.getId() != userByCpf.get().getId()) {
            throw new BadRequestException("CPF já cadastrado");
        }
        if(userByCellPhone.isPresent() && user.getId() != userByCellPhone.get().getId()) {
            throw new BadRequestException("Celular já cadastrado");
        }
        return repository.save(user);
    }

    @Transactional
    public User updatePassword(Long id, String oldPassword, String newPassword) {
        var entity = findById(id);

        var doesPasswordsMatches = new BCryptPasswordEncoder().matches(oldPassword, entity.getPassword());

        if(!doesPasswordsMatches) throw new BadRequestException("Senha antiga não confere");

        entity.setPassword(new BCryptPasswordEncoder().encode(newPassword));

        return repository.save(entity);
    }
    
    @Transactional
    public void delete(Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                String.format("Usuário de código %d não encontrado", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                String.format("Usuário de código %d não pode ser removido pois está em uso", id)
            );
        }
    }

    public User findByCellPhone(CellPhone cellPhone) {
        return repository.findByCellPhone(cellPhone).orElse(null);
    }
}
