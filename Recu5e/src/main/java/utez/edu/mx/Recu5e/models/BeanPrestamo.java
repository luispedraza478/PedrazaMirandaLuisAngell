package utez.edu.mx.Recu5e.models;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Table(name = "prestamo")
@Data
@NoArgsConstructor
public class BeanPrestamo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Date fechaSolicitud;
    private Date fechaDevolucion;
    private String estado;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private BeanUsuario usuario;

    @ManyToOne
    @JoinColumn(name = "equipo_id")
    private BeanEquipo equipo;
}
