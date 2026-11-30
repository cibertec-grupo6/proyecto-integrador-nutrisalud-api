package pe.com.nutrisalud.api.model.dto.request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class EvaluacionIMCRequest {

    @NotNull(message = "El ID del trabajador es obligatorio")
    private Long trabajadorId;

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "20.0", message = "El peso debe ser al menos 20.0 kg")
    @DecimalMax(value = "300.0", message = "El peso no puede superar los 300.0 kg")
    private Double pesoKg;

    @NotNull(message = "La talla es obligatoria")
    @DecimalMin(value = "0.50", message = "Ingresa la talla en metros (ej. 1.65). El valor mínimo es 0.50 m")
    @DecimalMax(value = "2.50", message = "Ingresa la talla en metros (ej. 1.65). El valor máximo es 2.50 m")
    private Double tallaM;
}
