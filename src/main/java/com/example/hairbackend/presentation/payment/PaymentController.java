package com.example.hairbackend.presentation.payment;

import com.example.hairbackend.domain.payment.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/payment")
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping("/update")
    public ResponseEntity<String> updatePayment(@RequestBody LinkedHashMap<String, Object> payload){
        paymentService.receiveEvent(payload);
        return ResponseEntity.ok("Received");
    }
}
