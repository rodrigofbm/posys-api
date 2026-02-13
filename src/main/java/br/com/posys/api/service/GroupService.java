package br.com.posys.api.service;

import java.util.List;

import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Group;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.posys.api.domain.repository.GroupRepository;

@Service
public class GroupService {
    private final GroupRepository repository;

    public GroupService(GroupRepository repository) {
        this.repository = repository;
    }

    public List<Group> list() {
        return repository.findAll();
    }

    public Group findById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException(String.format("Grupo de código %d não encontrado", id)));
    }

    @Transactional
    public Group save (Group group) {
        return repository.save(group);
    }

    @Transactional
    public Group update(Group group) {
        return repository.save(group);
    }
    
    @Transactional
    public void delete(Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch (EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                String.format("Grupo de código %d não encontrado", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                String.format("Grupo de código %d não pode ser removido pois está em uso", id)
            );
        }
    }
}
