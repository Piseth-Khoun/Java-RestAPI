package kh.edu.istad.javarestapipractice.repository;

import kh.edu.istad.javarestapipractice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
}
