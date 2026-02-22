package com.pruebaTecnica.Bibliotecas.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pruebaTecnica.Bibliotecas.Model.Library;
public interface LibraryRepository extends JpaRepository<Library, Long> {

    
  
}
