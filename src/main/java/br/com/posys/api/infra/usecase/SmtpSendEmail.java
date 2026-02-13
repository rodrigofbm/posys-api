package br.com.posys.api.infra.usecase;

import br.com.posys.api.core.email.EmailProperties;
import br.com.posys.api.domain.usecase.SendEmail;
import br.com.posys.api.infra.exception.EmailException;

import jakarta.mail.MessagingException;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.ui.freemarker.FreeMarkerTemplateUtils;

import freemarker.template.Configuration;

public class SmtpSendEmail implements SendEmail {
	private final EmailProperties emailProperties;
	private final JavaMailSender mailSender;
	private final Configuration freemarkerConfiguration;
	
	public SmtpSendEmail(EmailProperties emailProperties, JavaMailSender mailSender,
            Configuration freemarkerConfiguration) {
        this.emailProperties = emailProperties;
        this.mailSender = mailSender;
        this.freemarkerConfiguration = freemarkerConfiguration;
    }

    @Override
	public void send(Message message) {
		try {
			var body = processTemplate(message);
			var mimeMessage = mailSender.createMimeMessage();
			var helper = new MimeMessageHelper(mimeMessage, "UTF-8");
			helper.setFrom(emailProperties.getSender());
			helper.setTo(message.getReceivers().toArray(new String[0]));
			helper.setSubject(message.getSubject());
			helper.setText(body, true);

			mailSender.send(mimeMessage);
		} catch (MessagingException e) {
			throw new EmailException("Não foi possível enviar email", e);
		}
	}

	private String processTemplate(Message message) {
		try {
			var template = freemarkerConfiguration.getTemplate(message.getMessage());
			
			return FreeMarkerTemplateUtils.processTemplateIntoString(template, message.getVariables());
		} catch (Exception e) {
			throw new EmailException("Não foi possível montar o template do e-mail", e);
		}
	}
}
