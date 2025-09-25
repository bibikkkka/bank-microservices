package ru.t1.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;
import ru.t1.project.model.enums.CardStatus;
import ru.t1.project.model.enums.PaymentSystem;

@Entity
@Table(name = "cards")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Card extends AbstractPersistable<Long> {

    @Column(name = "ACCOUNT_ID")
    private Long accountId;

    @Column(name = "CARD_ID")
    private Long cardId;

    @Enumerated(EnumType.STRING)
    @Column(name = "PAYMENT_SYSTEM")
    private PaymentSystem paymentSystem;

    @Enumerated(EnumType.STRING)
    @Column(name = "CARD_STATUS")
    private CardStatus status;

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }
}
