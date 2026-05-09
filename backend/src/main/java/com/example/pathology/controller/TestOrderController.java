package com.example.pathology.controller;

import com.example.pathology.dto.TestOrderDto;
import com.example.pathology.dto.TestResultDto;
import com.example.pathology.entity.TestOrder;
import com.example.pathology.service.TestOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class TestOrderController {

    private final TestOrderService orderService;

    public TestOrderController(TestOrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<TestOrder> createOrder(@RequestBody TestOrderDto dto) {
        return ResponseEntity.ok(orderService.createOrder(dto));
    }

    @GetMapping("/today")
    public ResponseEntity<List<TestOrder>> getTodaysOrders() {
        return ResponseEntity.ok(orderService.getTodaysOrders());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TestOrder> getOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PutMapping("/{id}/result")
    public ResponseEntity<TestOrder> updateResult(@PathVariable Long id, @RequestBody TestResultDto resultDto) {
        return ResponseEntity.ok(orderService.updateResult(id, resultDto));
    }
}
