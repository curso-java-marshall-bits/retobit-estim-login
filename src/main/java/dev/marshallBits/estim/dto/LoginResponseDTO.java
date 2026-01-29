package dev.marshallBits.estim.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;


@NoArgsConstructor //* Constructor sin argumentos */
@AllArgsConstructor  //* Constructor con todos los argumentos */
@Data               //* Genera getters, setters, toString, equals, y hashCode */
@Builder            //* Patrón de diseño Builder para facilitar la creación de objetos */

public class LoginResponseDTO {
    private String token;
    private String username;
    private long id;
    private String email;


}
