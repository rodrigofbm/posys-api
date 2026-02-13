package br.com.posys.api.infra.dto.mobile.message;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class WhatsAppSendMessageResponse {
    @JsonProperty("messaging_product")
    public String messagingProduct;
    public List<Contact> contacts = new ArrayList<>();
    public List<Message> messages = new ArrayList<>();

    public String getMessagingProduct() {
        return messagingProduct;
    }

    public void setMessagingProduct(String messagingProduct) {
        this.messagingProduct = messagingProduct;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    public List<Message> getMessages() {
        return messages;
    }

    public void setMessages(List<Message> messages) {
        this.messages = messages;
    }
}
