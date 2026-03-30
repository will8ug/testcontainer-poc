package io.will.testcontainerpoc.repository;

import io.will.testcontainerpoc.domain.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
