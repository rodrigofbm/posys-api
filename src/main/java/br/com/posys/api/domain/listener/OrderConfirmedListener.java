package br.com.posys.api.domain.listener;

import br.com.posys.api.domain.event.OrderConfirmedEvent;
import br.com.posys.api.domain.model.Order;
import br.com.posys.api.domain.usecase.SendMobileMessage;
import br.com.posys.api.infra.dto.mobile.message.WhatsAppSendMessageRequest;
import br.com.posys.api.infra.dto.mobile.message.WhatsAppSendMessageResponse;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
public class OrderConfirmedListener {

    private final SendMobileMessage sendMobileMessage;

    public OrderConfirmedListener(SendMobileMessage sendMobileMessage) {
        this.sendMobileMessage = sendMobileMessage;
    }

    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMPLETION)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void onOrderConfirmed(OrderConfirmedEvent event) {
        updateAffiliateSoldQuantity(event.getOrder());
    }

    @TransactionalEventListener
    public void onOrderConfirmedNoTransactional(OrderConfirmedEvent event) {
        try {
            var request = new WhatsAppSendMessageRequest();
            var text = new WhatsAppSendMessageRequest().new Text();
            var order = event.getOrder();
            text.setPreview_url(false);
            text.setBody("Olá!! Seus números são: ");
            request.setMessagingProduct("whatsapp");
            request.setRecipientType("individual");
            request.setTo("5577991923641");
            request.setType("text");
            request.setText(text);
            var response = sendMobileMessage.sendMessage(request, WhatsAppSendMessageResponse.class);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateAffiliateSoldQuantity(Order order) {

    }
}
