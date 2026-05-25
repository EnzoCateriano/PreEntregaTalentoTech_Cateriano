package excepciones;

/**
 * Excepción que se ejecuta cuando se intenta asignar
 * un stock inválido (por ejemplo, un valor negativo).
 * O para señalar el caso en que un
 * cliente quiera comprar más unidades de las disponibles.
 */
public class StockInsuficienteException extends RuntimeException {

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
