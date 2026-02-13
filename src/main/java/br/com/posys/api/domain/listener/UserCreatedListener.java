package br.com.posys.api.domain.listener;

import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

import br.com.posys.api.domain.event.UserCreatedEvent;
import br.com.posys.api.domain.usecase.SendEmail;

@Component
public class UserCreatedListener {

    private final SendEmail sendEmail;

    public UserCreatedListener(SendEmail sendEmail) {
        this.sendEmail = sendEmail;
    }

    @TransactionalEventListener
    public void onUserCreated(UserCreatedEvent event) {
        var messageObj = new SendEmail.Message()
            .setMessage("welcome.html")
            .setVariable("customerName", event.getPerson().getName())
            .setReceiver(event.getPerson().getEmail())
            .setSubject("Bem-vindo");

        sendEmail.send(messageObj);
    }
}
