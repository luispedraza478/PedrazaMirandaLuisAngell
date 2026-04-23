package utez.edu.mx.Recu5e.controllers;


import org.springframework.web.bind.annotation.*;
import utez.edu.mx.Recu5e.dtos.PrestamoDTO;
import utez.edu.mx.Recu5e.models.BeanEquipo;
import utez.edu.mx.Recu5e.models.BeanPrestamo;
import utez.edu.mx.Recu5e.service.PrestamoService;

import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
@CrossOrigin(origins = "*")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/solicitar")
    public BeanPrestamo solicitarPrestamo(@RequestBody PrestamoDTO dto) {
        return prestamoService.solicitarPrestamo(dto);
    }

    @PutMapping("/aprobar/{idPrestamo}")
    public BeanPrestamo aprobarPrestamo(@PathVariable Integer idPrestamo) {
        return prestamoService.aprobarPrestamo(idPrestamo);
    }

    @PutMapping("/devolver/{idPrestamo}")
    public BeanPrestamo registrarDevolucion(@PathVariable Integer idPrestamo) {
        return prestamoService.registrarDevolucion(idPrestamo);
    }

    @PutMapping("/rechazar/{idPrestamo}")
    public BeanPrestamo rechazarPrestamo(@PathVariable Integer idPrestamo) {
        return prestamoService.rechazarPrestamo(idPrestamo);
    }

    @GetMapping("/equipos-disponibles")
    public List<BeanEquipo> buscarEquipoDisponiblePorNombre(@RequestParam String nombre) {
        return prestamoService.buscarEquipoDisponiblePorNombre(nombre);
    }
}