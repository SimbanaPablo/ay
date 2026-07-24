package com.programacion.distribuida.customers.rest;

import com.programacion.distribuida.customers.db.LineItem;
import com.programacion.distribuida.customers.service.OrderProcessInService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderProcessController {

    private final OrderProcessInService orderProcessInService;

    @PostMapping("/process-line-item")
    public ResponseEntity<String> processLineItem(@RequestBody LineItem lineItem) {

        orderProcessInService.processLineItem(lineItem);

        return ResponseEntity.ok("El LineItem fue procesado y el libro fue verificado correctamente en consola.");
    }
}
