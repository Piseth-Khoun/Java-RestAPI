package kh.edu.istad.javarestapipractice.repository;

import kh.edu.istad.javarestapipractice.model.Business;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface BusinessRepository extends JpaRepository<Business, UUID> {
}
