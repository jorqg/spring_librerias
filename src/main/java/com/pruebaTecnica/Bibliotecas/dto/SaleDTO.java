package com.pruebaTecnica.Bibliotecas.dto;

import java.time.LocalDate;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
class SaleDTO {

    private Long id;
     private LocalDate fechaVenta;
    private String estado;
    private Double total;


    
    private Long idLibrary;

    
    private List<BookDTO> books;
  
}
