package com.pruebaTecnica.Bibliotecas.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pruebaTecnica.Bibliotecas.Model.Sale;
public interface SaleRepository extends JpaRepository<Sale, Long> {
  
}
