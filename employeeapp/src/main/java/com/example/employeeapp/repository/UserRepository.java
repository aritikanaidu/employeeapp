package com.example.employeeapp.repository;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employeeapp.entity.AppUser;

public interface UserRepository extends JpaRepository<AppUser, String> {
Optional<AppUser> findByUsername(String username);
}
