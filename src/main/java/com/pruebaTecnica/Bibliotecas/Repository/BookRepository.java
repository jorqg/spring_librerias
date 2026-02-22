package com.pruebaTecnica.Bibliotecas.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pruebaTecnica.Bibliotecas.Model.Book;


public interface BookRepository extends JpaRepository<Book, Long> {
  
}
