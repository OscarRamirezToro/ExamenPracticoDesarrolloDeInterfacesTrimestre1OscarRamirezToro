package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Mascota {
    private int id;
    private String nombre;
    private String especie;
    private LocalDate fecha_nacimiento;
    private String nombre_dueno;
    private String telefono_dueno;
    private LocalDate ultima_visita;
    private List<Visita> visitas;

    public Mascota(int id, String nombre, String especie, LocalDate fecha_nacimiento,
                   String nombre_dueno, String telefono_dueno, LocalDate ultima_visita) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fecha_nacimiento = fecha_nacimiento;
        this.nombre_dueno = nombre_dueno;
        this.telefono_dueno = telefono_dueno;
        this.ultima_visita = ultima_visita;
        this.visitas = new ArrayList<>();
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEspecie() { return especie; }
    public void setEspecie(String especie) { this.especie = especie; }

    public LocalDate getFecha_nacimiento() { return fecha_nacimiento; }
    public void setFecha_nacimiento(LocalDate fecha_nacimiento) { this.fecha_nacimiento = fecha_nacimiento; }

    public String getNombre_dueno() { return nombre_dueno; }
    public void setNombre_dueno(String nombre_dueno) { this.nombre_dueno = nombre_dueno; }

    public String getTelefono_dueno() { return telefono_dueno; }
    public void setTelefono_dueno(String telefono_dueno) { this.telefono_dueno = telefono_dueno; }

    public LocalDate getUltima_visita() { return ultima_visita; }
    public void setUltima_visita(LocalDate ultima_visita) { this.ultima_visita = ultima_visita; }

    public List<Visita> getVisitas() { return visitas; }
    public void setVisitas(List<Visita> visitas) { this.visitas = visitas; }
}