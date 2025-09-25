package ru.t1.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ru.t1.project.model.ClientProduct;

@Repository
public interface ClientProductRepository extends JpaRepository<ClientProduct, Long> {
}
