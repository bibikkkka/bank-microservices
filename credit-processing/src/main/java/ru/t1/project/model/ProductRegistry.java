package ru.t1.project.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;

import java.time.LocalDate;

@Entity
@Table(name = "product_registry")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ProductRegistry extends AbstractPersistable<Long> {

    @Column(name = "CLIENT_ID")
    private Long clientId;

    @Column(name = "ACCOUNT_ID")
    private Long accountId;

    @Column(name = "PRODUCT_ID")
    private Long productId;

    @Column(name = "INTEREST_RATE")
    private Long interestRate;

    @Column(name = "OPEN_DATE")
    private LocalDate openDate;

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }
}
