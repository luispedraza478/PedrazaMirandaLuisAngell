package utez.edu.mx.Recu5e.service;

import org.springframework.stereotype.Service;
import utez.edu.mx.Recu5e.dtos.PrestamoDTO;
import utez.edu.mx.Recu5e.models.*;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final UsuarioRepository usuarioRepository;
    private final EquipoRepository equipoRepository;

    public PrestamoService(PrestamoRepository prestamoRepository,
                           UsuarioRepository usuarioRepository,
                           EquipoRepository equipoRepository) {
        this.prestamoRepository = prestamoRepository;
        this.usuarioRepository = usuarioRepository;
        this.equipoRepository = equipoRepository;
    }

    public BeanPrestamo solicitarPrestamo(PrestamoDTO data) {

        Optional<BeanUsuario> usuarioOpt = usuarioRepository.findById(data.getIdUsuario());
        Optional<BeanEquipo> equipoOpt = equipoRepository.findById(data.getIdEquipo());
        if (usuarioOpt.isEmpty()) {
            throw new RuntimeException("Usuario no encontrado");
        }
        if (equipoOpt.isEmpty()) {
            throw new RuntimeException("Equipo no encontrado");
        }
        BeanUsuario usuario = usuarioOpt.get();
        BeanEquipo equipo = equipoOpt.get();
        boolean fallo = false;

        if (!usuario.isActivo()) {
            fallo = true;
        }

        if (!equipo.isDisponible()) {
            fallo = true;
        }

        List<BeanPrestamo> prestamosActivos = prestamoRepository.findByUsuarioAndEstadoIn(
                usuario,
                Arrays.asList("SOLICITADO", "APROBADO")
        );

        if (prestamosActivos.size() >= 2) {
            fallo = true;
        }

        BeanPrestamo prestamo = new BeanPrestamo();
        prestamo.setUsuario(usuario);
        prestamo.setEquipo(equipo);
        prestamo.setFechaSolicitud(new Date());
        prestamo.setFechaDevolucion(data.getFechaDevolucion());

        if (fallo) {
            prestamo.setEstado("RECHAZADO");
        } else {
            prestamo.setEstado("SOLICITADO");
        }

        return prestamoRepository.save(prestamo);
    }

    public BeanPrestamo aprobarPrestamo(Integer idPrestamo) {
        Optional<BeanPrestamo> prestamoOpt = prestamoRepository.findById(idPrestamo);

        if (prestamoOpt.isEmpty()) {
            throw new RuntimeException("Préstamo no encontrado");
        }

        BeanPrestamo prestamo = prestamoOpt.get();

        if (!prestamo.getEstado().equals("SOLICITADO")) {
            throw new RuntimeException("Solo se pueden aprobar préstamos en estado SOLICITADO");
        }

        prestamo.setEstado("APROBADO");

        BeanEquipo equipo = prestamo.getEquipo();
        equipo.setDisponible(false);
        equipoRepository.save(equipo);

        return prestamoRepository.save(prestamo);
    }

    public BeanPrestamo registrarDevolucion(Integer idPrestamo) {
        Optional<BeanPrestamo> prestamoOpt = prestamoRepository.findById(idPrestamo);

        if (prestamoOpt.isEmpty()) {
            throw new RuntimeException("Préstamo no encontrado");
        }

        BeanPrestamo prestamo = prestamoOpt.get();

        prestamo.setEstado("DEVUELTO");
        prestamo.setFechaDevolucion(new Date());

        BeanEquipo equipo = prestamo.getEquipo();
        equipo.setDisponible(true);
        equipoRepository.save(equipo);

        return prestamoRepository.save(prestamo);
    }

    public BeanPrestamo rechazarPrestamo(Integer idPrestamo) {
        Optional<BeanPrestamo> prestamoOpt = prestamoRepository.findById(idPrestamo);

        if (prestamoOpt.isEmpty()) {
            throw new RuntimeException("Préstamo no encontrado");
        }

        BeanPrestamo prestamo = prestamoOpt.get();

        if (!prestamo.getEstado().equals("SOLICITADO")) {
            throw new RuntimeException("Solo se puede rechazar si está en estado SOLICITADO");
        }

        prestamo.setEstado("RECHAZADO");
        return prestamoRepository.save(prestamo);
    }

    public List<BeanEquipo> buscarEquipoDisponiblePorNombre(String nombre) {
        return equipoRepository.findByNombreContainingIgnoreCaseAndDisponibleTrue(nombre);
    }
}