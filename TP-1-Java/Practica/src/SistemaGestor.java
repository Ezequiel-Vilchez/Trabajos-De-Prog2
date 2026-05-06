/**
 * Clase SistemaGestor
 * Propósito: Esta clase se encarga de administrar las configuraciones principales 
 * y conexiones de nuestro sistema. 
 */
public class SistemaGestor {
    // Declaracion de constante con static y final (ejercicio 1.2)
    public static final int MAX_CONEXIONES =10;

    // Método para iniciar el sistema 
    public void iniciarSistema() {
        //Declaracion de variable local que solo se puede usar en el metodo
        String mensaje = "El numero de maximao de conexiones es: "; // Declaración de variable (ejercicio 1.3)
    
        System.out.println(mensaje + MAX_CONEXIONES); // Uso de la variable local y la constante

        
    }

}
