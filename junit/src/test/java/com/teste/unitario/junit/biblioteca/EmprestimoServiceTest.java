package com.teste.unitario.junit.biblioteca;

import com.teste.unitario.junit.domains.Book;
import com.teste.unitario.junit.domains.Emprestimo;
import com.teste.unitario.junit.domains.User;
import com.teste.unitario.junit.enus.StatusBook;
import com.teste.unitario.junit.enus.StatusEmprestimos;
import com.teste.unitario.junit.exception.BussinesExeception;
import com.teste.unitario.junit.records.EmprestimoDTO;
import com.teste.unitario.junit.respositories.BookRepository;
import com.teste.unitario.junit.respositories.EmprestimoRepository;
import com.teste.unitario.junit.respositories.UserRepository;
import com.teste.unitario.junit.services.EmprestimoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import static org.mockito.Mockito.when;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertThrows;

@ExtendWith(MockitoExtension.class)
public class EmprestimoServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private BookRepository bookRepository;

    @Mock
    private EmprestimoRepository emprestimoRepository;

    @InjectMocks
    EmprestimoService emprestimoService;

    private User user;

    private User user2;

    private User user3;

    private List<Book> books;

    private List<Book> books2;

    private Emprestimo emprestimo1;

    private Emprestimo emprestimo2;

    private Emprestimo emprestimo3;

    private Emprestimo emprestimo4;

    private Emprestimo emprestimo5;

    private Emprestimo emprestimo6;

    private Book book4;



    @BeforeEach
    public void setup() {

       user = new User( 1L ,"Bruno");
       user2 = new User(2L, "Lucas");
       user3 = new User(3L, "Pedro");

     Book book1 = new Book(1L, "Harry Pother", StatusBook.DISPONIVEL );
     Book book2 = new Book(2L, "Teste", StatusBook.DISPONIVEL );
     Book book3 = new Book(3L, "Teste2", StatusBook.DISPONIVEL );
     book4 = new Book(4L, "Teste3", StatusBook.INDISPONIVEL);

     books = List.of(book1,book2,book3);
     books2 = List.of(book4);

     emprestimo1 = new Emprestimo(1L, user, books);
     emprestimo2 = new Emprestimo(2L, user, books);
     emprestimo3 = new Emprestimo(3L, user, books);
     emprestimo4 = new Emprestimo(4L, user2, books);
     emprestimo5 = new Emprestimo(5L, user3, books2);
     emprestimo6 = new Emprestimo(6L, user, books);

        emprestimo1.setStatus(StatusEmprestimos.ANDAMENTO);
        emprestimo2.setStatus(StatusEmprestimos.ANDAMENTO);
        emprestimo3.setStatus(StatusEmprestimos.ANDAMENTO);
        emprestimo4.setStatus(StatusEmprestimos.ATRASO);
        emprestimo5.setStatus(StatusEmprestimos.ANDAMENTO);
        emprestimo6.setStatus(StatusEmprestimos.ANDAMENTO);

     user.setEmprestimos(List.of(emprestimo1, emprestimo2, emprestimo3, emprestimo6));
     user2.setEmprestimos(List.of(emprestimo4));
     user3.setEmprestimos(List.of(emprestimo5));
    }

    @Test
        void naoDevePermitirMaisDeTresImprestimosAtivos() {

        // simula o metodo
        when(userRepository.findById(1l)).thenReturn(Optional.of(user));

        EmprestimoDTO dto = new EmprestimoDTO(user, books);


        BussinesExeception ex = assertThrows(
                BussinesExeception.class,
                () -> emprestimoService.createEmprestimo(dto));

        assertEquals("Usuario com mais de 3 emprestimos ativos" , ex.getMessage());
    }

    @Test
        void usuarioAtradoNaoConseguePegarLivro() {
        when(userRepository.findById(2L)).thenReturn(Optional.of(user2));

        EmprestimoDTO dto = new EmprestimoDTO(user2,books);

        BussinesExeception ex = assertThrows(
                BussinesExeception.class,
                () -> emprestimoService.createEmprestimo(dto));

        assertEquals("Usuario está com atraso no emprestimo", ex.getMessage());
    }

    @Test void usuarioNaoPodePegarLivroIndisponivel() {
        when(userRepository.findById(3L)).thenReturn(Optional.of(user3));
        when(bookRepository.findById(book4.getId())).thenReturn(Optional.of(book4));

        EmprestimoDTO dto = new EmprestimoDTO(user3, books2);

        BussinesExeception ex = assertThrows(
                BussinesExeception.class,
                () -> emprestimoService.createEmprestimo(dto));

        assertEquals("Livro indisponivel",  ex.getMessage());
    }

    @Test void devolucaoAtualizaStatusELiberaLivro() {

        Book livro = new Book();
        livro.setStatus(StatusBook.INDISPONIVEL);

        Emprestimo emprestimo = new Emprestimo();
        emprestimo.setStatus(StatusEmprestimos.ANDAMENTO);
        emprestimo.setId(10L);
        emprestimo.setBooks(List.of(livro));

       when(emprestimoRepository.findById(10L)).thenReturn(Optional.of(emprestimo));

        emprestimoService.devolucao(10L);

        assertEquals(StatusEmprestimos.ENCERRADA, emprestimo.getStatus());
        assertEquals(StatusBook.DISPONIVEL, livro.getStatus());


    }
}
