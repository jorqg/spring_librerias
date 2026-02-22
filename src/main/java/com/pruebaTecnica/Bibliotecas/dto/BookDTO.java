package com.pruebaTecnica.Bibliotecas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
class BookDTO {
    private Long id;
    private String titulo;
    private String isbn;
    private Boolean disponible;
  
}
