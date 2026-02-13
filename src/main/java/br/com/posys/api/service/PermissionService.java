package br.com.posys.api.service;

import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Permission;
import br.com.posys.api.domain.repository.PermissionRepository;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PermissionService {
    private final PermissionRepository repository;

    public PermissionService(PermissionRepository repository) {
        this.repository = repository;
    }

    public List<Permission> list() {
        return repository.findAll();
    }

    public Permission findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException(String.format("Permissão de código %d não encontrada", id)));
    }

    @Transactional
    public Permission save (Permission permission) {
        return repository.save(permission);
    }

    @Transactional
    public Permission update(Permission permission) {
        return repository.save(permission);
    }

    @Transactional
    public void delete(Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                    String.format("Permissão de código %d não encontrada", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                    String.format("Permissão de código %d não pode ser removida pois está em uso", id)
            );
        }
    }
}
