package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models;

import java.time.LocalDate;

public class Visita {
    private int id;
    private LocalDate fecha;
    private String motivo;
    private double importe;
    private Mascota mascota;

    public Visita(int id, LocalDate fecha, String motivo, double importe, Mascota mascota) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
        this.mascota = mascota;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public double getImporte() { return importe; }
    public void setImporte(double importe) { this.importe = importe; }

    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }
}