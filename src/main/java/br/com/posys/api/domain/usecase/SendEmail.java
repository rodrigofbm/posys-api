package br.com.posys.api.domain.usecase;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public interface SendEmail {
	void send(Message message);
	
	class Message {
		private Set<String> receivers = new HashSet<>();
		private String subject;
		private String message;
		private Map<String, Object> variables = new HashMap<>();
		
		public Set<String> getReceivers() {
			return receivers;
		}
		
		public Message setReceiver(String receiver) {
			this.receivers.add(receiver);
			return this;
		}
		
		public String getSubject() {
			return subject;
		}
		
		public Message setSubject(String subject) {
			this.subject = subject;
			return this;
		}
		
		public String getMessage() {
			return message;
		}
		
		public Message setMessage(String message) {
			this.message = message;
			return this;
		}

		public Map<String, Object> getVariables() {
			return variables;
		}

		public Message setVariable(String key, Object value) {
			this.variables.put(key, value);
			return this;
		}
	}
}
