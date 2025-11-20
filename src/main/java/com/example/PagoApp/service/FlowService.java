package com.example.PagoApp.service;

import org.springframework.stereotype.Service;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Map;
import java.util.TreeMap;

@Service
public class FlowService {

    // Guarda tus credenciales de forma segura (ej. en application.properties)
    private final String apiKey = "TU_API_KEY_DE_FLOW";
    private final String secretKey = "TU_SECRET_KEY_DE_FLOW";
    private final String flowApiUrl = "https://sandbox.flow.cl/api/payment/create";

    public String crearUrlDePago(Double monto, String ordenId) throws Exception {
        // 1. Preparar los parámetros para Flow en orden alfabético
        Map<String, String> params = new TreeMap<>();
        params.put("apiKey", apiKey);
        params.put("commerceOrder", ordenId);
        params.put("subject", "Compra en App Videojuegos");
        params.put("currency", "CLP");
        params.put("amount", String.valueOf(monto.intValue()));
        params.put("email", "usuario@ejemplo.com"); // Debes obtener el email del usuario autenticado
        params.put("urlConfirmation", "https://TU_DOMINIO.com/api/pagos/confirmar");
        params.put("urlReturn", "https://app.retorno/pago"); // Una URL custom para detectar en la app

        // 2. Crear la firma
        String signature = generarFirma(params);
        params.put("s", signature);

        // 3. Llamar a la API de Flow (usando RestTemplate, WebClient, etc.)
        // Aquí usamos un ejemplo simple. En producción, usa WebClient.
        // ... Lógica para hacer el POST a flowApiUrl con los `params` ...
        
        // Simulación de la respuesta de Flow
        String responseToken = "TOKEN_RECIBIDO_DE_FLOW";
        String responseUrl = flowApiUrl.replace("/api/payment/create", "/payment/pay");

        // 4. Construir la URL final y devolverla
        return responseUrl + "?token=" + responseToken;
    }

    private String generarFirma(Map<String, String> params) throws NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder toSign = new StringBuilder();
        // El orden alfabético es crucial
        for (Map.Entry<String, String> entry : params.entrySet()) {
            toSign.append(entry.getKey()).append(entry.getValue());
        }

        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
        SecretKeySpec secret_key = new SecretKeySpec(secretKey.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
        sha256_HMAC.init(secret_key);

        byte[] hash = sha256_HMAC.doFinal(toSign.toString().getBytes(StandardCharsets.UTF_8));
        return toHexString(hash);
    }

    private String toHexString(byte[] bytes) {
        try (Formatter formatter = new Formatter()) {
            for (byte b : bytes) {
                formatter.format("%02x", b);
            }
            return formatter.toString();
        }
    }
}
 

