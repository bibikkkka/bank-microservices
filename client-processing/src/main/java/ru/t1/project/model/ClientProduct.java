package ru.t1.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;
import ru.t1.project.model.enums.ClientProductStatus;

import java.time.LocalDate;

@Entity
@Table(name = "client_products")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ClientProduct extends AbstractPersistable<Long> {

    @ManyToOne(optional = false)
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @ManyToOne(optional = false)
    @JoinColumn(name = "PRODUCT_ID")
    private Product product;

    @Column(name = "OPEN_DATE", nullable = false)
    private LocalDate openDate;

    @Column(name = "CLOSE_DATE")
    private LocalDate closeDate;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", nullable = false)
    private ClientProductStatus status;

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }
}
