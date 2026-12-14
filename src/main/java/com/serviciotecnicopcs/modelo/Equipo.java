package com.serviciotecnicopcs.modelo;

public abstract class Equipo implements com.serviciotecnicopcs.modelo.Calculable {
    private int id;
    private String marca;
    private int almacenamientoGb;
    private int mesesUso;
    private int costoServicio;

    public Equipo(String marca, int almacenamientoGb, int mesesUso) {
        setMarca(marca);
        setAlmacenamientoGb(almacenamientoGb);
        setMesesUso(mesesUso);
    }

    public Equipo(int id, String marca, int almacenamientoGb, int mesesUso) {
        this(marca, almacenamientoGb, mesesUso);
        this.id = id;
    }

    public abstract String getTipoEquipo();
    public abstract String getDetalleEspecifico();

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca del equipo no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public int getAlmacenamientoGb() { return almacenamientoGb; }
    public void setAlmacenamientoGb(int almacenamientoGb) {
        if (almacenamientoGb <= 0) {
            throw new IllegalArgumentException("El almacenamiento debe ser un número entero mayor a 0.");
        }
        this.almacenamientoGb = almacenamientoGb;
    }

    public int getMesesUso() { return mesesUso; }
    public void setMesesUso(int mesesUso) {
        if (mesesUso <= 0) {
            throw new IllegalArgumentException("Los meses de uso deben ser un número entero mayor a 0.");
        }
        this.mesesUso = mesesUso;
    }

    public int getCostoServicio() { return costoServicio; }
    protected void setCostoServicio(int costoServicio) { this.costoServicio = costoServicio; }
}