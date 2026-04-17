package cl.usm.ejerciciotipoc1.Entities;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.io.Serializable;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Document (collection = "peliculas")
public class Pelicula implements Serializable {
    @Id
    @NotBlank
    private String nombre;
    @NotBlank
    private String nombreAbreviado;
    @Min(value = 0)
    private int edad;
    @NotBlank
    private String genero;
}
