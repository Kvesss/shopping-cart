package com.example.shoppingcart.model.price;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class Price {

    @NotNull(message = "Amount must be defined")
    private BigDecimal amount;

    @Min(value = 1, message = "Recurrences needs to be a positive integer")
    @NotNull(message = "Number of recurrences must be defined")
    private Integer recurrences;

    public Price(final BigDecimal amount, final Integer recurrences) {
        this.amount = amount;
        this.recurrences = recurrences;
    }

    public Price(final BigDecimal amount) {
        this.amount = amount;
        this.recurrences = 1;
    }

    public Price() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public Integer getRecurrences() {
        return recurrences;
    }

}
