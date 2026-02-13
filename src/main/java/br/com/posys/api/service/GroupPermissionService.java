package br.com.posys.api.service;

import br.com.posys.api.domain.exception.EntityNotFoundException;
import br.com.posys.api.domain.repository.GroupRepository;
import br.com.posys.api.domain.repository.PermissionRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GroupPermissionService {
    private final GroupRepository groupRepository;
    private final PermissionRepository permissionRepository;

    public GroupPermissionService(GroupRepository groupRepository, PermissionRepository permissionRepository) {
        this.groupRepository = groupRepository;
        this.permissionRepository = permissionRepository;
    }

    @Transactional
    public void removePermission(Long groupId, Long permissionId) {
        var group = groupRepository.findById(groupId).orElseThrow(() -> new EntityNotFoundException(
            String.format("Grupo de código %d não encontrado", groupId)
        ));
        var permission = permissionRepository.findById(permissionId).orElseThrow(() -> new EntityNotFoundException(
            String.format("Permissão de código %d não encontrada", permissionId)
        ));

        group.removePermission(permission);
    }

    @Transactional
    public void addPermission(Long groupId, Long permissionId) {
        var group = groupRepository.findById(groupId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Grupo de código %d não encontrado", groupId)
        ));
        var permission = permissionRepository.findById(permissionId).orElseThrow(() -> new EntityNotFoundException(
                String.format("Permissão de código %d não encontrada", permissionId)
        ));

        group.addPermission(permission);
    }
}
