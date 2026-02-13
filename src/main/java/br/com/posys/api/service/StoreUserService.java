package br.com.posys.api.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.repository.StoreRepository;
import br.com.posys.api.domain.repository.UserRepository;

@Service
public class StoreUserService {
    private final StoreRepository storeRepository;
    private final UserRepository userRepository;

    public StoreUserService(StoreRepository storeRepository, UserRepository userRepository) {
        this.storeRepository = storeRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void removeUser(Long storeId, Long userId) {
        var store = storeRepository.findById(storeId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Loja de código %d não encontrada", storeId)
        ));
        var user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Usuário de código %d não encontrado", userId)
        ));

        store.removeUser(user);
    }

    @Transactional
    public void addUser(Long storeId, Long userId) {
        var store = storeRepository.findById(storeId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Loja de código %d não encontrada", storeId)
        ));
        var user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Usuário de código %d não encontrado", userId)
        ));

        store.addUser(user);
    }
}
