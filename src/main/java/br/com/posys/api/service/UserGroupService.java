package br.com.posys.api.service;

import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.repository.GroupRepository;
import br.com.posys.api.domain.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserGroupService {
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;

    public UserGroupService(UserRepository userRepository, GroupRepository groupRepository) {
        this.userRepository = userRepository;
        this.groupRepository = groupRepository;
    }

    @Transactional
    public void addGroup(Long userId, Long groupId) {
        var user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException(
            String.format("Usuário de código %d não encontrado", userId)
        ));
        var group = groupRepository.findById(groupId).orElseThrow(() -> new EntityNotFoundException(
            String.format("Grupo de código %d não encontrado", groupId)
        ));

        user.addGroup(group);
    }

    @Transactional
    public void removeGroup(Long userId, Long groupId) {
        var user = userRepository.findById(userId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Usuário de código %d não encontrado", userId)
        ));
        var group = groupRepository.findById(groupId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Grupo de código %d não encontrado", groupId)
        ));

        user.removeGroup(group);
    }
}
