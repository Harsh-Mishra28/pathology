package com.example.pathology.service;

import com.example.pathology.dto.TestOrderDto;
import com.example.pathology.dto.TestResultDto;
import com.example.pathology.entity.PathologyTest;
import com.example.pathology.entity.TestOrder;
import com.example.pathology.repository.TestOrderRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class TestOrderService {

    private final TestOrderRepository orderRepository;
    private final PathologyTestService testService;

    public TestOrderService(TestOrderRepository orderRepository, PathologyTestService testService) {
        this.orderRepository = orderRepository;
        this.testService = testService;
    }

    public TestOrder createOrder(TestOrderDto dto) {
        PathologyTest test = testService.getTestById(dto.getTestId());

        TestOrder order = new TestOrder();
        order.setOrderNumber("ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
        order.setPatientName(dto.getPatientName());
        order.setPatientPhone(dto.getPatientPhone());
        order.setSelectedTest(test);
        order.setOrderDate(LocalDate.now());
        order.setStatus(TestOrder.OrderStatus.PENDING);

        return orderRepository.save(order);
    }

    public List<TestOrder> getTodaysOrders() {
        return orderRepository.findByOrderDate(LocalDate.now());
    }

    public TestOrder getOrderById(@org.springframework.lang.NonNull Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public TestOrder updateResult(@org.springframework.lang.NonNull Long id, TestResultDto resultDto) {
        TestOrder order = getOrderById(id);
        order.setResultValue(resultDto.getResultValue());
        order.setTechnicianNotes(resultDto.getTechnicianNotes());
        order.setStatus(TestOrder.OrderStatus.COMPLETED);
        return orderRepository.save(order);
    }
}
