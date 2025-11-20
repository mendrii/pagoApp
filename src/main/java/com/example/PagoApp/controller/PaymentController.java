package com.example.PagoApp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

import com.example.PagoApp.dtos.Pagos.IniciarPagoRequest;
import com.example.PagoApp.dtos.Pagos.IniciarPagoResponse;
import com.example.PagoApp.service.FlowService;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/pagos")
@RestController
public class PaymentController {
     @Autowired
    private FlowService flowService;

    @PostMapping("/iniciar")
    public ResponseEntity<IniciarPagoResponse> iniciarPago(@RequestBody IniciarPagoRequest request) {
        try {
            String urlDePago = flowService.crearUrlDePago(request.getMonto(), request.getOrdenId());
            IniciarPagoResponse response = new IniciarPagoResponse(urlDePago);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            // Manejar errores
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/confirmar") // Este es el Webhook que Flow llamará
    public ResponseEntity<Void> confirmarPago(@RequestParam Map<String, String> flowResponse) {
        // 1. Validar la firma de la respuesta de Flow para asegurar que es legítima.
        // 2. Extraer el `commerceOrder` y el estado del pago.
        // 3. Actualizar tu base de datos (marcar la orden como PAGADA o RECHAZADA).
        System.out.println("Confirmación de Flow recibida: " + flowResponse.toString());
        return ResponseEntity.ok().build();
    }
}

