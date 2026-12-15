package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.dao;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Visita;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VisitaDAO {
    private static final List<Visita> visitas = new ArrayList<>();
    private static int contadorId = 1;

    static void cargarDatosIniciales(List<Mascota> mascotas) {
        if (!visitas.isEmpty() || mascotas.size() < 6) return;

        Mascota toby = mascotas.get(0);
        Mascota misu = mascotas.get(1);
        Mascota tambor = mascotas.get(2);
        Mascota kira = mascotas.get(3);
        Mascota salem = mascotas.get(4);
        Mascota loki = mascotas.get(5);

        registrarInterno(LocalDate.of(2026, 6, 12), "Vacuna polivalente", 45.00, toby);
        registrarInterno(LocalDate.of(2026, 11, 10), "Revisión dental y limpieza", 85.50, toby);

        registrarInterno(LocalDate.of(2026, 10, 5), "Desparasitación interna y externa", 32.00, misu);

        registrarInterno(LocalDate.of(2026, 9, 18), "Corte de uñas y revisión general", 25.00, tambor);

        registrarInterno(LocalDate.of(2026, 4, 2), "Vacuna rabia", 35.00, kira);
        registrarInterno(LocalDate.of(2026, 12, 1), "Ecografía abdominal", 110.00, kira);

        registrarInterno(LocalDate.of(2026, 8, 30), "Cura por pequeña herida", 40.00, salem);

        registrarInterno(LocalDate.of(2026, 11, 28), "Vacuna moquillo y revisión", 50.00, loki);
    }

    private static Visita registrarInterno(LocalDate fecha, String motivo, double importe, Mascota mascota) {
        Visita v = new Visita(contadorId++, fecha, motivo, importe, mascota);
        visitas.add(v);
        mascota.getVisitas().add(v);

        if (mascota.getUltima_visita() == null || fecha.isAfter(mascota.getUltima_visita())) {
            mascota.setUltima_visita(fecha);
        }
        return v;
    }

    public List<Visita> obtenerTodas() {
        return new ArrayList<>(visitas);
    }

    public Visita buscarPorId(int id) {
        for (Visita v : visitas) {
            if (v.getId() == id) {
                return v;
            }
        }
        return null;
    }

    public List<Visita> obtenerPorMascota(int idMascota) {
        List<Visita> resultado = new ArrayList<>();
        for (Visita v : visitas) {
            if (v.getMascota() != null && v.getMascota().getId() == idMascota) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public Visita insertar(LocalDate fecha, String motivo, double importe, Mascota mascota) {
        if (mascota == null) {
            throw new IllegalArgumentException("Una visita debe estar asociada a una mascota existente.");
        }
        return registrarInterno(fecha, motivo, importe, mascota);
    }

    public boolean actualizar(Visita visitaActualizada) {
        for (int i = 0; i < visitas.size(); i++) {
            if (visitas.get(i).getId() == visitaActualizada.getId()) {
                visitas.set(i, visitaActualizada);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        Visita v = buscarPorId(id);
        if (v != null) {
            if (v.getMascota() != null) {
                v.getMascota().getVisitas().remove(v);
            }
            return visitas.remove(v);
        }
        return false;
    }

    static void eliminarPorMascota(int idMascota) {
        visitas.removeIf(v -> v.getMascota() != null && v.getMascota().getId() == idMascota);
    }
}