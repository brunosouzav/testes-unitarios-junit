package com.teste.unitario.junit.services;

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
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class EmprestimoService {

    private final EmprestimoRepository emprestimoRepository;

    private final UserRepository userRepository;

    private final BookRepository bookRepository;


    public String createEmprestimo(EmprestimoDTO emprestimoDTO) {
      User user =  userRepository.findById(emprestimoDTO.user().getId())
              .orElseThrow(() -> new BussinesExeception("User não encontrado"));

      List<Emprestimo> emprestimos = user.getEmprestimos();

      int count  = 0;
      for(Emprestimo checkEmprestimo: emprestimos) {

            if(checkEmprestimo.getStatus() == StatusEmprestimos.ATRASO) {
              throw new BussinesExeception("Usuario está com atraso no emprestimo");
            }

            if(checkEmprestimo.getStatus() == StatusEmprestimos.ANDAMENTO) {
              count ++;
            }

            if(count>= 3) {
                throw new BussinesExeception("Usuario com mais de 3 emprestimos ativos");
            }
      }

      List<Book> booksEntidades = new ArrayList<>();
      for(Book checkBooks: emprestimoDTO.books()) {
         Book entityBook =  bookRepository.findById(checkBooks.getId())
                  .orElseThrow(() -> new BussinesExeception(("Livro Não encontrado")));

          if(entityBook.getStatus()!= StatusBook.DISPONIVEL) {
                throw new BussinesExeception(("Livro indisponivel")) ;
            }
          entityBook.setStatus(StatusBook.INDISPONIVEL);
          booksEntidades.add(entityBook);
      }
       bookRepository.saveAll(booksEntidades);
       Emprestimo emprestimo = new Emprestimo();
       emprestimo.setBooks(booksEntidades);
       emprestimo.setUser(user);
       emprestimoRepository.save(emprestimo);
     return "Emprestimo realizado com sucesso";
    }

    public String devolucao(Long idEmprestimo) {
       Emprestimo emprestimo =  emprestimoRepository.findById(idEmprestimo)
               .orElseThrow(() -> new BussinesExeception("Id do imprestimo invalido"));

       List<Book> books =  emprestimo.getBooks();

       books.forEach(b-> b.setStatus(StatusBook.DISPONIVEL));
       bookRepository.saveAll(books);

       emprestimo.setStatus(StatusEmprestimos.ENCERRADA);
       emprestimoRepository.save(emprestimo);
        return "Emprestimo realizado com sucesso";
    }

}
