package ru.t1.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;
import ru.t1.project.model.enums.AccountStatus;

import java.math.BigDecimal;

@Entity
@Table(name = "accounts")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Account extends AbstractPersistable<Long> {

    @Column(name = "CLIENT_ID")
    private Long clientId;

    @Column(name = "BALANCE", precision = 19, scale = 2)
    private BigDecimal balance;

    @Column(name = "PRODUCT_ID")
    private Long productId;

    @Column(name = "INTEREST_RATE")
    private Long interestRate;

    @Column(name = "IS_RECALC")
    private Boolean isRecalc;

    @Column(name = "CARD_EXIST")
    private Boolean cardExist;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS")
    private AccountStatus status;

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }
}
