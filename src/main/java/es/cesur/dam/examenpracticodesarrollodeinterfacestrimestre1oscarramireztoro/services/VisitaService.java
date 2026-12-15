package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.services;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.dao.MascotaDAO;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.dao.VisitaDAO;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Visita;
import java.time.LocalDate;
import java.util.List;

public class VisitaService {
    private final VisitaDAO visitaDAO;
    private final MascotaDAO mascotaDAO;

    public VisitaService() {
        this.visitaDAO = new VisitaDAO();
        this.mascotaDAO = new MascotaDAO();
    }

    public List<Visita> listarTodas() {
        return visitaDAO.obtenerTodas();
    }

    public List<Visita> listarHistorialMascota(int idMascota) {
        return visitaDAO.obtenerPorMascota(idMascota);
    }

    public Visita registrarVisita(int idMascota, LocalDate fecha, String motivo, double importe) {
        Mascota mascota = mascotaDAO.buscarPorId(idMascota);
        if (mascota == null) {
            throw new IllegalArgumentException("No existe ninguna mascota con ID " + idMascota);
        }
        if (motivo == null || motivo.isBlank()) {
            throw new IllegalArgumentException("El motivo de la visita es obligatorio.");
        }
        if (importe < 0) {
            throw new IllegalArgumentException("El importe no puede ser negativo.");
        }

        LocalDate fechaEfectiva = (fecha != null) ? fecha : LocalDate.now();
        Visita nuevaVisita = new Visita(0, fechaEfectiva, motivo, importe, mascota);

        visitaDAO.insertar(nuevaVisita);

        mascota.getVisitas().add(nuevaVisita);
        if (mascota.getUltima_visita() == null || fechaEfectiva.isAfter(mascota.getUltima_visita())) {
            mascota.setUltima_visita(fechaEfectiva);
            mascotaDAO.actualizar(mascota);
        }

        return nuevaVisita;
    }

    public boolean eliminarVisita(int idVisita) {
        Visita visita = visitaDAO.buscarPorId(idVisita);
        if (visita == null) {
            return false;
        }

        Mascota mascota = visita.getMascota();
        if (mascota != null) {
            mascota.getVisitas().remove(visita);
            recalcularUltimaVisita(mascota);
            mascotaDAO.actualizar(mascota);
        }

        return visitaDAO.eliminar(idVisita);
    }

    public double calcularTotalFacturadoMascota(int idMascota) {
        double total = 0.0;
        for (Visita v : visitaDAO.obtenerPorMascota(idMascota)) {
            total += v.getImporte();
        }
        return total;
    }

    private void recalcularUltimaVisita(Mascota mascota) {
        LocalDate masReciente = null;
        for (Visita v : mascota.getVisitas()) {
            if (masReciente == null || v.getFecha().isAfter(masReciente)) {
                masReciente = v.getFecha();
            }
        }
        mascota.setUltima_visita(masReciente);
    }
}