
package com.biblioteca.multas.dto;

public class MultaResponse {

    private String seccion;
    private double multaPorDia;
    private int diasAtraso;
    private double multaTotal;

    public MultaResponse() {
    }

    public MultaResponse(String seccion, double multaPorDia,
                         int diasAtraso, double multaTotal) {
        this.seccion = seccion;
        this.multaPorDia = multaPorDia;
        this.diasAtraso = diasAtraso;
        this.multaTotal = multaTotal;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public double getMultaPorDia() {
        return multaPorDia;
    }

    public void setMultaPorDia(double multaPorDia) {
        this.multaPorDia = multaPorDia;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;
    }

    public double getMultaTotal() {
        return multaTotal;
    }

    public void setMultaTotal(double multaTotal) {
        this.multaTotal = multaTotal;
    }
}
