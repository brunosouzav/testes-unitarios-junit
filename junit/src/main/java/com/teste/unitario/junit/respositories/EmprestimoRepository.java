package com.teste.unitario.junit.respositories;

import com.teste.unitario.junit.domains.Emprestimo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmprestimoRepository extends JpaRepository<Emprestimo, Long> {
}
