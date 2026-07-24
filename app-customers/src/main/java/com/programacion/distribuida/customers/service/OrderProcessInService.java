package com.programacion.distribuida.customers.service;

import com.programacion.distribuida.customers.clients.BookRestClient;
import com.programacion.distribuida.customers.db.LineItem;
import com.programacion.distribuida.customers.dto.BookDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderProcessInService {

    private final BookRestClient bookRestClient;

    public void processLineItem(LineItem lineItem) {

        BookDto book = bookRestClient.getBookByIsbn(lineItem.getIsbn());

        System.out.println("Libro encontrado: " + book.getTitle() + " - Precio: " + book.getPrice());
    }
}
