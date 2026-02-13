package br.com.posys.api.infra.dto.payment;

import java.time.OffsetDateTime;

public class MercadoPagoResponse {
    public Long id;
    public String currency_id;
    public Object date_approved;
    public OffsetDateTime date_created;
    public OffsetDateTime date_last_updated;
    public OffsetDateTime date_of_expiration;
    public String description;
    public int installments;
    public double transaction_amount;
    public String issuer_id;
    public String money_release_status;
    public Object notification_url;
    public String operation_type;
    public PaymentMethod payment_method;
    public String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCurrency_id() {
        return currency_id;
    }

    public void setCurrency_id(String currency_id) {
        this.currency_id = currency_id;
    }

    public Object getDate_approved() {
        return date_approved;
    }

    public void setDate_approved(Object date_approved) {
        this.date_approved = date_approved;
    }

    public OffsetDateTime getDate_created() {
        return date_created;
    }

    public void setDate_created(OffsetDateTime date_created) {
        this.date_created = date_created;
    }

    public OffsetDateTime getDate_last_updated() {
        return date_last_updated;
    }

    public void setDate_last_updated(OffsetDateTime date_last_updated) {
        this.date_last_updated = date_last_updated;
    }

    public OffsetDateTime getDate_of_expiration() {
        return date_of_expiration;
    }

    public void setDate_of_expiration(OffsetDateTime date_of_expiration) {
        this.date_of_expiration = date_of_expiration;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getInstallments() {
        return installments;
    }

    public void setInstallments(int installments) {
        this.installments = installments;
    }

    public double getTransaction_amount() {
        return transaction_amount;
    }

    public void setTransaction_amount(double transaction_amount) {
        this.transaction_amount = transaction_amount;
    }

    public String getIssuer_id() {
        return issuer_id;
    }

    public void setIssuer_id(String issuer_id) {
        this.issuer_id = issuer_id;
    }

    public String getMoney_release_status() {
        return money_release_status;
    }

    public void setMoney_release_status(String money_release_status) {
        this.money_release_status = money_release_status;
    }

    public Object getNotification_url() {
        return notification_url;
    }

    public void setNotification_url(Object notification_url) {
        this.notification_url = notification_url;
    }

    public String getOperation_type() {
        return operation_type;
    }

    public void setOperation_type(String operation_type) {
        this.operation_type = operation_type;
    }

    public PaymentMethod getPayment_method() {
        return payment_method;
    }

    public void setPayment_method(PaymentMethod payment_method) {
        this.payment_method = payment_method;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public class PaymentMethod{
        public String id;
        public String issuer_id;
        public String type;
    }
}
