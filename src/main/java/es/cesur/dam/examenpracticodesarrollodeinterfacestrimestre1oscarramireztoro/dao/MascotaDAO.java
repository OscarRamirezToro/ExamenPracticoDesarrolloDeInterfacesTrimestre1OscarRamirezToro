package es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.dao;

import es.cesur.dam.examenpracticodesarrollodeinterfacestrimestre1oscarramireztoro.models.Mascota;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MascotaDAO {
    private static final List<Mascota> mascotas = new ArrayList<>();
    private static int contadorId = 1;

    static {
        // 6 mascotas de 4 especies distintas (Perro, Gato, Conejo, Hurón)
        mascotas.add(new Mascota(contadorId++, "Toby", "Perro", LocalDate.of(2020, 5, 14),
                "Carlos Mendoza", "612345678", LocalDate.of(2026, 11, 10)));
        mascotas.add(new Mascota(contadorId++, "Misu", "Gato", LocalDate.of(2021, 8, 22),
                "Laura Gómez", "623456789", LocalDate.of(2026, 10, 5)));
        mascotas.add(new Mascota(contadorId++, "Tambor", "Conejo", LocalDate.of(2023, 2, 10),
                "Elena Ruiz", "634567890", LocalDate.of(2026, 9, 18)));
        mascotas.add(new Mascota(contadorId++, "Kira", "Perro", LocalDate.of(2019, 11, 3),
                "Javier Torres", "645678901", LocalDate.of(2026, 12, 1)));
        mascotas.add(new Mascota(contadorId++, "Salem", "Gato", LocalDate.of(2022, 4, 19),
                "Marta Navarro", "656789012", LocalDate.of(2026, 8, 30)));
        mascotas.add(new Mascota(contadorId++, "Loki", "Hurón", LocalDate.of(2024, 1, 25),
                "Pablo Ortega", "667890123", LocalDate.of(2026, 11, 28)));
    }

    public List<Mascota> obtenerTodas() {
        return new ArrayList<>(mascotas);
    }

    public Mascota buscarPorId(int id) {
        for (Mascota m : mascotas) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public List<Mascota> buscarPorEspecie(String especie) {
        List<Mascota> resultado = new ArrayList<>();
        for (Mascota m : mascotas) {
            if (m.getEspecie().equalsIgnoreCase(especie)) {
                resultado.add(m);
            }
        }
        return resultado;
    }

    public Mascota insertar(Mascota mascota) {
        mascota.setId(contadorId++);
        mascotas.add(mascota);
        return mascota;
    }

    public boolean actualizar(Mascota mascotaActualizada) {
        for (int i = 0; i < mascotas.size(); i++) {
            if (mascotas.get(i).getId() == mascotaActualizada.getId()) {
                mascotas.set(i, mascotaActualizada);
                return true;
            }
        }
        return false;
    }

    public boolean eliminar(int id) {
        return mascotas.removeIf(m -> m.getId() == id);
    }
}