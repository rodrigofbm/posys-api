package br.com.posys.api.application.assembler.permission;

import br.com.posys.api.domain.model.Permission;
import br.com.posys.api.application.input.permission.PermissionRequest;

import org.springframework.stereotype.Component;

import org.modelmapper.ModelMapper;

@Component
public class PermissionAssembler {
    private final ModelMapper mapper;

    public PermissionAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public Permission toDomainObject(PermissionRequest request) {
        return mapper.map(request, Permission.class);
    }

    public void copyToDomainObject(PermissionRequest request, Permission permission) {
        var permissionId = permission.getId().longValue();
        mapper.map(request, permission);
        permission.setId(permissionId);
    }
}
