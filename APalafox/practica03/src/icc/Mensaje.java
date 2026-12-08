/**
 * Clase que representa un mensaje telefónico almacenado en una contestadora,
 * manteniendo su contenido de texto y el estado que indica si ya fue escuchado.
 *
 * @author Aarón Palafox Solís
 * @version 1.0
 */
public class Mensaje {
    private String contenido;
    private boolean escuchado;

    /**
     * Constructor por omisión que inicializa un mensaje vacío y sin escuchar.
     */
    public Mensaje() {
        contenido = "";
        escuchado = false;
    }

    /**
     * Constructor que crea un mensaje con el contenido especificado
     * y lo marca inicialmente como no escuchado.
     *
     * @param contenido El texto o cuerpo del mensaje.
     */
    public Mensaje(String contenido) {
        this.contenido = contenido;
        this.escuchado = false;
    }

    /**
     * Obtiene el contenido textual del mensaje sin alterar su estado.
     *
     * @return La cadena con el contenido del mensaje.
     */
    public String getContenido() {
        return contenido;
    }

    /**
     * Obtiene el estado actual de lectura del mensaje.
     *
     * @return {@code true} si el mensaje ya fue escuchado; {@code false} en caso contrario.
     */
    public boolean getEscuchado() {
        return escuchado;
    }

    /**
     * Modifica el contenido textual del mensaje.
     *
     * @param contenido El nuevo texto que tendrá el mensaje.
     */
    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    /**
     * Modifica el estado que indica si el mensaje ha sido escuchado.
     *
     * @param escuchado {@code true} para marcarlo como escuchado; {@code false} como no escuchado.
     */
    public void setEscuchado(boolean escuchado) {
        this.escuchado = escuchado;
    }

    /**
     * Reproduce el mensaje devolviendo su contenido y marcándolo como escuchado.
     *
     * @return El cuerpo del mensaje almacenado.
     */
    public String escuchar() {
        escuchado = true;
        return contenido;
    }

    /**
     * Verifica si el mensaje ya fue escuchado anteriormente.
     *
     * @return {@code true} si ya fue escuchado; {@code false} si aún no se escucha.
     */
    public boolean fueEscuchado() {
        return escuchado;
    }
}
