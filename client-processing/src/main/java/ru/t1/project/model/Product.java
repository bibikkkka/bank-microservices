package ru.t1.project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.AbstractPersistable;
import ru.t1.project.model.enums.ProductKey;

import java.time.LocalDate;

@Entity
@Table(name = "products")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Product extends AbstractPersistable<Long> {

    @Column(name = "NAME")
    private String name;

    @Column(name = "KEY")
    private ProductKey key;

    @Column(name = "CREATED_DATE")
    private LocalDate createdDate;

    @Transient
    public String getProductId() {
        return getId() + key.name();
    }

    @Override
    public Long getId() {
        return super.getId();
    }

    @Override
    public void setId(Long id) {
        super.setId(id);
    }
}
