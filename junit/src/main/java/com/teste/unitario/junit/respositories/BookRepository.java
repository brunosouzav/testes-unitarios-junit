package com.teste.unitario.junit.respositories;

import com.teste.unitario.junit.domains.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
}
