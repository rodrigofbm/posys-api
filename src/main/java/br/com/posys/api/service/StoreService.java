package br.com.posys.api.service;

import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.Store;
import br.com.posys.api.domain.repository.StoreRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class StoreService {
    private final StoreRepository repository;

    public StoreService(StoreRepository repository) {
        this.repository = repository;
    }

    public List<Store> list() {
        return repository.findAll();
    }

    public Store getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                String.format("LOja de código %d não encontrada", id)
        ));
    }

    @Transactional
    public Store save(Store store) {
        return repository.save(store);
    }

    @Transactional
    public Store update(Long id, Store store) {
        return repository.save(store);
    }

    @Transactional
    public void active(Long id) {
        var entity = getById(id);
        entity.setActive(true);
    }

    @Transactional
    public void active(List<Long> ids) {
        ids.forEach(this::active);
    }

    @Transactional
    public void inactive(Long id) {
        var entity = getById(id);
        entity.setActive(false);
    }

    @Transactional
    public void inactive(List<Long> ids) {
        ids.forEach(this::inactive);
    }

    @Transactional
    public void open(Long id) {
        var entity = getById(id);
        entity.setOpen(true);
    }

    @Transactional
    public void close(Long id) {
        var entity = getById(id);
        entity.setOpen(false);
    }

    @Transactional
    public void delete(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch(EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                    String.format("Loja de código %d não encontrada", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                    String.format("Loja de código %d não pode ser removida pois está em uso", id)
            );
        }
    }
}