package br.com.posys.api.application.assembler.group;

import br.com.posys.api.domain.model.Group;
import br.com.posys.api.application.input.group.GroupRequest;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Component;

@Component
public class GroupAssembler {
    private final ModelMapper mapper;

    public GroupAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public Group toDomainObject(GroupRequest request) {
        return mapper.map(request, Group.class);
    }

    public void copyToDomainObject(GroupRequest request, Group group) {
        var groupId = group.getId().longValue();
        mapper.map(request, group);
        group.setId(groupId);
    }
}
