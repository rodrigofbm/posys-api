package br.com.posys.api.domain.enumeration;

import java.util.Arrays;
import java.util.List;

public enum RaffleStatus {
    CREATED("Criado"),
    STARTED("Iniciado", CREATED),
    FINISHED("Finalizado", STARTED),
    CANCELED("Cancelado", CREATED);

    private String description;
    private List<RaffleStatus> previousStatusAllowed;

    RaffleStatus(String description, RaffleStatus... previousStatusAllowed) {
        this.description = description;
        this.previousStatusAllowed = Arrays.asList(previousStatusAllowed);
    }

    public String getDescription() {
        return description;
    }

    public boolean canChangeToNewStatus(RaffleStatus newStatus) {
        return newStatus.previousStatusAllowed.contains(this);
    }
}
