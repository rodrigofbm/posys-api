package br.com.posys.api.service;

import jakarta.transaction.Transactional;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.State;
import br.com.posys.api.domain.repository.StateRepository;

@Service
public class StateService {
    private final StateRepository repository;

    public StateService(StateRepository repository) {
        this.repository = repository;
    }

    public List<State> list() {
        return repository.findAll();
    }

    public State getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                String.format("Estado de código %d não encontrado", id)
        ));
    }

    @Transactional
    public State save(State state) {
        return repository.save(state);
    }

    @Transactional
    public State update(Long id, State state) {
        return repository.save(state);
    }

    @Transactional
    public void delete(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch(EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                    String.format("Estado de código %d não encontrado", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                    String.format("Estado de código %d não pode ser removido, pois está em uso", id)
            );
        }
    }
}