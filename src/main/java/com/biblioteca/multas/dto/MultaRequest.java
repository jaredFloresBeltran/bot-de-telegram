
package com.biblioteca.multas.dto;

public class MultaRequest {

    private String seccion;
    private int diasAtraso;

    public MultaRequest() {
    }

    public MultaRequest(String seccion, int diasAtraso) {
        this.seccion = seccion;
        this.diasAtraso = diasAtraso;
    }

    public String getSeccion() {
        return seccion;
    }

    public void setSeccion(String seccion) {
        this.seccion = seccion;
    }

    public int getDiasAtraso() {
        return diasAtraso;
    }

    public void setDiasAtraso(int diasAtraso) {
        this.diasAtraso = diasAtraso;
    }
}
