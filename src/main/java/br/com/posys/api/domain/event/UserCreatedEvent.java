package br.com.posys.api.domain.event;

import br.com.posys.api.domain.model.Person;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserCreatedEvent {
    private Person person;
}
