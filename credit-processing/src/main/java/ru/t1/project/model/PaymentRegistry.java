package ru.t1.project.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "payment_registry")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentRegistry extends AbstractPersistable<Long> {

    @Column(name = "PRODUCT_REGISTRY_ID")
    private Long productRegistryId;

    @Column(name = "PAYMENT_DATE")
    private LocalDate paymentDate;

    @Column(name = "PAYMENT_AMOUNT", precision = 19, scale = 2)
    private BigDecimal paymentAmount;

    @Column(name = "INTEREST_RATE_AMOUNT", precision = 19, scale = 2)
    private BigDecimal interestRateAmount;

    @Column(name = "DEBT_AMOUNT", precision = 19, scale = 2)
    private BigDecimal debtAmount;

    @Column(name = "EXPIRED")
    private Boolean expired;

    @Column(name = "PAYMENT_EXPIRATION_DATE")
    private LocalDate paymentExpirationDate;

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }
}
