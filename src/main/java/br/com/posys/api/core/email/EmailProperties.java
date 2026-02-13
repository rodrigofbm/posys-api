package br.com.posys.api.core.email;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("posys.email")
public class EmailProperties {
	private String sender;
	private SendEmailType type = SendEmailType.FAKE;

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}

	public SendEmailType getType() {
		return type;
	}

	public void setType(SendEmailType type) {
		this.type = type;
	}

	public enum SendEmailType {
		FAKE, SMTP
	}
}
