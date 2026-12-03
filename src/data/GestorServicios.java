package data;

import model.ServicioTuristico;
import model.RutaGastronomica;
import model.PaseoLacustre;
import model.ExcursionCultural;

import java.util.List;
import java.util.ArrayList;


/**
 * Clase encargada de gestionar la creación de objetos de prueba
 * de cada una de las subclases de ServicioTuristico.
 * Prepara los objetos para ser utilizados y mostrados desde Main.
 */
public class GestorServicios {

    // Declaración de colección genérica basada en la superclase
    private List<ServicioTuristico> listaServicios;

    // Constructor de la clase
    public GestorServicios() {
        this.listaServicios = new ArrayList<>();
        /**
         * Llamamos al método dentro del constructor
         * para crear automáticamente los objetos
         */
        cargarServiciosIniciales();
    }

    /**
     * Método para crear objetos iniciales de las distintas subclases
     * y agregarlos a la colección
     */
    private void cargarServiciosIniciales() {
        // 1.RutaGastronomica
        listaServicios.add(new RutaGastronomica("Sabores de Frutillar y Kuchen Tradicional", 4.5, 4));

        // 2. PaseoLacustre
        listaServicios.add(new PaseoLacustre("Navegación Lago Todos los Santos", 3.0, "Catamarán"));

        // 3. ExcursionCultural
        listaServicios.add(new ExcursionCultural("Circuito Colonización Alemana", 4.0, "Museo Colonial Alemán"));

        // 4. RutaGastronomica
        listaServicios.add(new RutaGastronomica("Ruta del Salmón y Curanto en Angelmó", 5.0, 3));

        // 5. PaseoLacustre
        listaServicios.add(new PaseoLacustre("Travesía Bahía de Puerto Varas", 1.5, "Lancha Techada"));
    }

    // Método getter que retorne la colección al Main
    public List<ServicioTuristico> getListaServicios() {
        return this.listaServicios;
    }

    /**
     * Recorre la colección genérica mediante un bucle for-each,
     * utilizando una referencia (método) de la superclase ServicioTuristico.
     * Aplica polimorfismo al invocar el método mostrarInformacion(),
     * ejecutando la versión sobrescrita correspondiente a cada subclase.
     */
    public void mostrarServicios() {
        for (ServicioTuristico servicio : listaServicios) {
            System.out.println(servicio.mostrarInformacion());
        }
    }

}