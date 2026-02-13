package br.com.posys.api.infra.usecase;

import br.com.posys.api.domain.usecase.SendEmail;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FakeSendEmail implements SendEmail {

    @Override
    public void send(Message message) {
        log.info(message.getMessage() + " - " + message.getReceivers());
    }

}
