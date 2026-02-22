package com.pruebaTecnica.Bibliotecas.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

class LibraryDTO {

    private Long id;
    private String nombre;
    private String direccion;
  
}
