package kh.edu.istad.javarestapipractice.repository;

import kh.edu.istad.javarestapipractice.model.Customer;
import kh.edu.istad.javarestapipractice.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CustomerRepository extends JpaRepository<Customer, UUID> {
}
