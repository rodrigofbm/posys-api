package br.com.posys.api.domain.insights.response;

public class CustomerSummary {
    private Long customerId;
    private String name;
    private Integer quantity;

    public CustomerSummary(Long customerId, String name, Integer quantity) {
        this.customerId = customerId;
        this.name = name;
        this.quantity = quantity;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
}
