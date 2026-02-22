package com.pruebaTecnica.Bibliotecas.Model;
import jakarta.persistence.GenerationType;

import java.time.LocalDate;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Sale {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate fechaVenta;
    private String estado;
    private Double total;

    //Books
    @OneToMany
    private Sale_book saleDetails;

    //Customers
    @ManyToOne
    private Customer customer;

}
