package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.service;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.dao.MascotaDAO;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.dao.VisitaDAO;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Visita;
import java.time.LocalDate;
import java.util.List;

public class MascotaService {
    private final MascotaDAO mascotaDAO;
    private final VisitaDAO visitaDAO;

    public MascotaService() {
        this.mascotaDAO = new MascotaDAO();
        this.visitaDAO = new VisitaDAO();
    }

    public List<Mascota> listarTodas() {
        return mascotaDAO.obtenerTodas();
    }

    public Mascota obtenerPorId(int id) {
        return mascotaDAO.buscarPorId(id);
    }

    public List<Mascota> filtrarPorEspecie(String especie) {
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("La especie no puede estar vacía.");
        }
        return mascotaDAO.buscarPorEspecie(especie);
    }

    public Mascota registrarMascota(String nombre, String especie, LocalDate fechaNacimiento,
                                    String nombreDueno, String telefonoDueno) {
        if (nombre == null || nombre.isBlank() || especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("El nombre y la especie de la mascota son obligatorios.");
        }
        if (nombreDueno == null || nombreDueno.isBlank()) {
            throw new IllegalArgumentException("El nombre del dueño es obligatorio.");
        }

        // Una mascota recién dada de alta sin visitas aún tiene ultima_visita a null
        Mascota nueva = new Mascota(0, nombre, especie, fechaNacimiento, nombreDueno, telefonoDueno, null);
        return mascotaDAO.insertar(nueva);
    }

    public boolean actualizarDatosMascota(Mascota mascota) {
        if (mascota == null || mascotaDAO.buscarPorId(mascota.getId()) == null) {
            return false;
        }
        return mascotaDAO.actualizar(mascota);
    }

    public boolean eliminarMascotaConHistorial(int idMascota) {
        Mascota mascota = mascotaDAO.buscarPorId(idMascota);
        if (mascota == null) {
            return false;
        }

        // Integridad referencial: eliminamos primero sus visitas asociadas
        List<Visita> visitasAsociadas = visitaDAO.obtenerPorMascota(idMascota);
        for (Visita v : visitasAsociadas) {
            visitaDAO.eliminar(v.getId());
        }

        return mascotaDAO.eliminar(idMascota);
    }
}