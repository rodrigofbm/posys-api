package br.com.posys.api.infra.dto.mobile.message;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Contact {
    public String input;
    @JsonProperty("wa_id")
    public String waId;

    public String getInput() {
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }

    public String getWaId() {
        return waId;
    }

    public void setWaId(String waId) {
        this.waId = waId;
    }
}
