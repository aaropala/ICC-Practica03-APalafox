import java.util.Scanner;
/**
 * Clase que simula el funcionamiento de una contestadora telefónica mediante
 * un arreglo de objetos {@code Mensaje}, permitiendo almacenar, revisar el
 * mensaje más reciente y escuchar todos los mensajes pendientes.
 *
 * @author Aarón Palafox Solís
 * @version 1.0
 */
public class Contestadora {
    private Mensaje[] mensajes;
    private int ultimoIndice;

    /**
     * Constructor por omisión que crea una contestadora con capacidad para 10 mensajes.
     */
    public Contestadora() {
        mensajes = new Mensaje[10];
        ultimoIndice = -1;
    }

    /**
     * Constructor que crea una contestadora con la capacidad indicada por el usuario.
     *
     * @param capacidad El número máximo de mensajes que puede almacenar la contestadora.
     */
    public Contestadora(int capacidad) {
        if (capacidad > 0) {
            mensajes = new Mensaje[capacidad];
        } else {
            mensajes = new Mensaje[10];
        }
        ultimoIndice = -1;
    }

    /**
     * Agrega un mensaje en la primera casilla disponible del arreglo (nula o ya escuchada).
     * Si todas las casillas contienen mensajes sin escuchar, informa que está llena.
     *
     * @param nuevoMensaje El objeto {@code Mensaje} que se desea guardar.
     */
    public void agregarMensaje(Mensaje nuevoMensaje) {
        int i = 0;
        boolean agregado = false;

        while (i < mensajes.length && !agregado) {
            if (mensajes[i] == null || mensajes[i].fueEscuchado()) {
                mensajes[i] = nuevoMensaje;
                ultimoIndice = i;
                agregado = true;
            }
            i++;
        }

        if (!agregado) {
            System.out.println("La Contestadora está llena!");
        }
    }

    /**
     * Muestra en pantalla el mensaje más reciente que aún no haya sido escuchado
     * y lo marca como escuchado. Si no hay mensajes nuevos, lo indica en consola.
     */
    public void escucharMensaje() {
        if (ultimoIndice >= 0 && mensajes[ultimoIndice] != null && !mensajes[ultimoIndice].fueEscuchado()) {
            System.out.println(mensajes[ultimoIndice].escuchar());
            return;
        }

        int i = mensajes.length - 1;
        boolean encontrado = false;

        while (i >= 0 && !encontrado) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                System.out.println(mensajes[i].escuchar());
                encontrado = true;
            }
            i--;
        }

        if (!encontrado) {
            System.out.println("No hay Mensajes");
        }
    }

    /**
     * Muestra en pantalla todos los mensajes no nulos que aún no han sido escuchados,
     * marcándolos como escuchados e indicando al final cuántos mensajes se leyeron.
     */
    public void escucharMensajes() {
        int i = 0;
        int contador = 0;

        while (i < mensajes.length) {
            if (mensajes[i] != null && !mensajes[i].fueEscuchado()) {
                contador++;
                System.out.println("Mensaje " + contador + ": " + mensajes[i].escuchar());
            }
            i++;
        }

        if (contador > 0) {
            System.out.println(contador + " mensaje (s) escuchados");
        } else {
            System.out.println("No hay Mensajes");
        }
    }

    /**
     * Método principal que despliega el menú interactivo de la contestadora
     * y gestiona las opciones seleccionadas por el usuario.
     *
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Contestadora contestadora = new Contestadora();
        int opcion = 0;

        do {
            System.out.println("Contestadora");
            System.out.println("1. Agregar mensaje");
            System.out.println("2. Revisar mensaje reciente");
            System.out.println("3. Revisar mensajes");
            System.out.println("4. Salir");
            System.out.print("Seleccione la opcion --> ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                opcion = 0;
            }

            if (opcion == 1) {
                System.out.print("Introduce Mensaje --> ");
                String texto = scanner.nextLine();
                Mensaje mensaje = new Mensaje(texto);
                contestadora.agregarMensaje(mensaje);
            } else if (opcion == 2) {
                contestadora.escucharMensaje();
            } else if (opcion == 3) {
                contestadora.escucharMensajes();
            } else if (opcion != 4) {
                System.out.println("Opcion no valida.");
            }
        } while (opcion != 4);
    }
}
