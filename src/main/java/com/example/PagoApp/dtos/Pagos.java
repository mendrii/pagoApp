package com.example.PagoApp.dtos;

public class Pagos {

  // --- Request desde la App Móvil ---
  public static class IniciarPagoRequest {
    private Double monto;
    private String ordenId;

    public IniciarPagoRequest() {
    }

    public IniciarPagoRequest(Double monto, String ordenId) {
      this.monto = monto;
      this.ordenId = ordenId;
    }

    public Double getMonto() {
      return monto;
    }

    public void setMonto(Double monto) {
      this.monto = monto;
    }

    public String getOrdenId() {
      return ordenId;
    }

    public void setOrdenId(String ordenId) {
      this.ordenId = ordenId;
    }
  }

  // --- Response para la App Móvil ---
  public static class IniciarPagoResponse {
    private String paymentUrl;

    public IniciarPagoResponse() {
    }

    public IniciarPagoResponse(String paymentUrl) {
      this.paymentUrl = paymentUrl;
    }

    public String getPaymentUrl() {
      return paymentUrl;
    }

    public void setPaymentUrl(String paymentUrl) {
      this.paymentUrl = paymentUrl;
    }
  }

}
