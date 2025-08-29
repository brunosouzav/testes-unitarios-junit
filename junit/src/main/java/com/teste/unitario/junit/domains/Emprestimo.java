package com.teste.unitario.junit.domains;

import com.teste.unitario.junit.enus.StatusEmprestimos;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "tb_emprestimo")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Emprestimo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToMany
    @JoinTable(
            name = "emprestimo_livro",
            joinColumns = @JoinColumn(name = "emprestimo_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    private List<Book> books;

    private LocalDateTime dataEmprestimo;

    private LocalDateTime dataDevolucao;

    private StatusEmprestimos status;

    public Emprestimo(LocalDateTime dataEmprestimo) {
        this.dataEmprestimo = LocalDateTime.now();
        this.dataDevolucao =  dataEmprestimo.plusDays(7);
        this.status = StatusEmprestimos.ANDAMENTO;
    }

    public Emprestimo(Long id, User user, List<Book> books) {
        this.id = id;
        this.user = user;
        this.books = books;
    }
}
