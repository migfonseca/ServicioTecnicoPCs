package com.serviciotecnicopcs.modelo;

public class Notebook extends Equipo {
    private String modelo;
    private boolean garantiaVigente;

    public Notebook(String marca, int almacenamientoGb, int mesesUso, String modelo, boolean garantiaVigente) {
        super(marca, almacenamientoGb, mesesUso);
        setModelo(modelo);
        this.garantiaVigente = garantiaVigente;
        setCostoServicio(calcularCostoServicio());
    }

    public Notebook(int id, String marca, int almacenamientoGb, int mesesUso, String modelo, boolean garantiaVigente) {
        super(id, marca, almacenamientoGb, mesesUso);
        setModelo(modelo);
        this.garantiaVigente = garantiaVigente;
        setCostoServicio(calcularCostoServicio());
    }

    @Override
    public int calcularCostoServicio() {
        int precioBase = 30000;
        return garantiaVigente ? precioBase : precioBase + 10000;
    }

    @Override
    public String getTipoEquipo() { return "Notebook"; }

    @Override
    public String getDetalleEspecifico() {
        return "Modelo: " + modelo + " | Garantía: " + (garantiaVigente ? "Vigente" : "No vigente");
    }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo del notebook no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public boolean isGarantiaVigente() { return garantiaVigente; }
    public void setGarantiaVigente(boolean garantiaVigente) {
        this.garantiaVigente = garantiaVigente;
        setCostoServicio(calcularCostoServicio());
    }
}
