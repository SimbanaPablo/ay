package com.programacion.distribuida.customers.clients;

import com.programacion.distribuida.customers.dto.BookDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "app-books")
public interface BookRestClient {
    @GetMapping("/books/{isbn}")
    BookDto getBookByIsbn(@PathVariable("isbn") String isbn);
}
