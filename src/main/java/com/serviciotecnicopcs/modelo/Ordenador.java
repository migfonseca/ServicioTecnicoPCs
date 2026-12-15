package com.serviciotecnicopcs.modelo;

public class Ordenador extends Equipo {
    private boolean tieneTarjetaGrafica;

    public Ordenador(String marca, int almacenamientoGb, int mesesUso, boolean tieneTarjetaGrafica) {
        super(marca, almacenamientoGb, mesesUso);
        this.tieneTarjetaGrafica = tieneTarjetaGrafica;
        setCostoServicio(calcularCostoServicio());
    }

    public Ordenador(int id, String marca, int almacenamientoGb, int mesesUso, boolean tieneTarjetaGrafica) {
        super(id, marca, almacenamientoGb, mesesUso);
        this.tieneTarjetaGrafica = tieneTarjetaGrafica;
        setCostoServicio(calcularCostoServicio());
    }

    @Override
    public int calcularCostoServicio() {
        int precioBase = 35000;
        return tieneTarjetaGrafica ? precioBase + 15000 : precioBase;
    }

    @Override
    public String getTipoEquipo() { return "Ordenador"; }

    @Override
    public String getDetalleEspecifico() {
        return tieneTarjetaGrafica ? "Tarjeta gráfica dedicada" : "Gráficos integrados";
    }

    public boolean isTieneTarjetaGrafica() { return tieneTarjetaGrafica; }
    public void setTieneTarjetaGrafica(boolean tieneTarjetaGrafica) {
        this.tieneTarjetaGrafica = tieneTarjetaGrafica;
        setCostoServicio(calcularCostoServicio());
    }
}
