package br.com.posys.api.service;

import br.com.posys.api.domain.exception.EntityInUseException;
import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.model.City;
import br.com.posys.api.domain.repository.CityRepository;
import br.com.posys.api.domain.repository.StateRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Service
public class CityService {
    private final CityRepository repository;
    private final StateRepository stateRepository;

    public CityService(CityRepository repository, StateRepository stateRepository) {
        this.repository = repository;
        this.stateRepository = stateRepository;
    }

    public List<City> list() {
        return repository.findAll();
    }

    public City getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new EntityNotFoundException(
                String.format("Cidade de código %d não encontrada", id)
        ));
    }

    @Transactional
    public City save(City city) {
        var state = stateRepository.findById(city.getState().getId())
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format("Estado de código %d não encontrado", city.getState().getId())));
        city.setState(state);
        return repository.save(city);
    }

    @Transactional
    public City update(Long id, City city) {
        return repository.save(city);
    }

    @Transactional
    public void delete(@PathVariable Long id) {
        try {
            repository.deleteById(id);
            repository.flush();
        } catch(EmptyResultDataAccessException e) {
            throw new EntityNotFoundException(
                    String.format("Cidade de código %d não encontrada", id)
            );
        } catch (DataIntegrityViolationException e) {
            throw new EntityInUseException(
                    String.format("Cidade de código %d não pode ser removida pois está em uso", id)
            );
        }
    }
}
