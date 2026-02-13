package br.com.posys.api.core.email;

import br.com.posys.api.domain.usecase.SendEmail;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.javamail.JavaMailSender;

import br.com.posys.api.infra.usecase.FakeSendEmail;
import br.com.posys.api.infra.usecase.SmtpSendEmail;

import freemarker.template.Configuration;

@org.springframework.context.annotation.Configuration
public class EmailConfig {
    private final EmailProperties properties;
    private final JavaMailSender mailSender;
    private final Configuration freemarkerConfiguration;

    public EmailConfig(EmailProperties properties, JavaMailSender mailSender, Configuration freemarkerConfiguration) {
        this.properties = properties;
        this.mailSender = mailSender;
        this.freemarkerConfiguration = freemarkerConfiguration;
    }

    @Bean
    public SendEmail sendEmail() {
        if(properties.getType().equals(EmailProperties.SendEmailType.FAKE))
            return new FakeSendEmail();
        else
            return new SmtpSendEmail(properties, mailSender, freemarkerConfiguration);
    }
}
