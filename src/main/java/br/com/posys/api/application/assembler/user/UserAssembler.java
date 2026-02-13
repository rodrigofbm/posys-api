package br.com.posys.api.application.assembler.user;

import br.com.posys.api.application.input.user.UserCreateRequest;
import br.com.posys.api.application.input.user.UserUpdateRequest;
import br.com.posys.api.domain.model.User;

import org.modelmapper.ModelMapper;

import org.springframework.stereotype.Component;

@Component
public class UserAssembler {
    private final ModelMapper mapper;

    public UserAssembler(ModelMapper mapper) {
        this.mapper = mapper;
    }

    public User toDomainObject(UserCreateRequest request) {
        return mapper.map(request, User.class);
    }

    public void copyToDomainObject(UserCreateRequest request, User user) {
        var userId = user.getId().longValue();
        mapper.map(request, user);
        user.setId(userId);
    }

    public void copyToDomainObject(UserUpdateRequest request, User user) {
        var userId = user.getId().longValue();
        mapper.map(request, user);
        user.setId(userId);
    }
}
