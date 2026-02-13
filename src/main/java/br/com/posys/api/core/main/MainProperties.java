package br.com.posys.api.core.main;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("posys.main")
public class MainProperties {
    private int maxQuotas;

    public int getMaxQuotas() {
        return maxQuotas;
    }

    public void setMaxQuotas(int maxQuotas) {
        this.maxQuotas = maxQuotas;
    }
}
