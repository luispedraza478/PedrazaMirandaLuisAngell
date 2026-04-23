package utez.edu.mx.Recu5e.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
public class PrestamoDTO {
    private Integer idUsuario;
    private Integer idEquipo;
    private Date fechaDevolucion;
}