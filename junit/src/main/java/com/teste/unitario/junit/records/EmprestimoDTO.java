package com.teste.unitario.junit.records;

import com.teste.unitario.junit.domains.Book;
import com.teste.unitario.junit.domains.User;

import java.time.LocalDateTime;
import java.util.List;

public record EmprestimoDTO(

        User user,

        List<Book> books
) {
}
