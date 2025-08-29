package com.teste.unitario.junit.respositories;

import com.teste.unitario.junit.domains.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}
