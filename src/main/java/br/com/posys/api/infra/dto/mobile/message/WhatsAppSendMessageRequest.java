package br.com.posys.api.infra.dto.mobile.message;

import com.fasterxml.jackson.annotation.JsonProperty;

public class WhatsAppSendMessageRequest {
    @JsonProperty("messaging_product")
    public String messagingProduct;
    @JsonProperty("recipient_type")
    public String recipientType;
    public String to;
    public String type;
    public Template template;
    public Text text;

    public String getMessagingProduct() {
        return messagingProduct;
    }

    public void setMessagingProduct(String messagingProduct) {
        this.messagingProduct = messagingProduct;
    }

    public String getRecipientType() {
        return recipientType;
    }

    public void setRecipientType(String recipientType) {
        this.recipientType = recipientType;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Template getTemplate() {
        return template;
    }

    public void setTemplate(Template template) {
        this.template = template;
    }

    public Text getText() {
        return text;
    }

    public void setText(Text text) {
        this.text = text;
    }

    public class Language {
        public String code;

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }
    }

    public class Template {
        public String name;
        public Language language;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public Language getLanguage() {
            return language;
        }

        public void setLanguage(Language language) {
            this.language = language;
        }
    }

    public class Text {
        public boolean preview_url;
        public String body;

        public boolean isPreview_url() {
            return preview_url;
        }

        public void setPreview_url(boolean preview_url) {
            this.preview_url = preview_url;
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }
    }
}
