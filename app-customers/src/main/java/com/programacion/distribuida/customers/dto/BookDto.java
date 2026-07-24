package com.programacion.distribuida.customers.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BookDto {
    private String isbn;
    private String title;
    private BigDecimal price;
}
