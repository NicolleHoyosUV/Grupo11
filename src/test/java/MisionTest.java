import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MisionTest {
    // Esta prueba verifica una propiedad del modelo, no la regla de capacidad.
    @Test void protegeLaListaDeCargas() {
        // Preparamos una lista modificable para observar si el modelo mantiene una copia.
        var cargas = new ArrayList<>(List.of(400, 600));
        var mision = new Mision("Aurora", 1000, cargas);
        // Modificamos la lista original después de construir la misión.
        cargas.add(50);
        // La lista de la misión debe conservar solo los dos valores iniciales.
        assertEquals(List.of(400, 600), mision.cargasKg());
    }
    // RETO: agreguen pruebas del evaluador; estas aún no están cubiertas.

    private final EvaluadorMision evaluador = new EvaluadorMision();

    @Test
    void aceptaCapacidadExacta() {
        var mision = new Mision("Aurora", 1000, List.of(400, 600));
        assertTrue(evaluador.puedeDespegar(mision));
    }

    @Test
    void aceptaCargaInferiorAlLimite() {
        var mision = new Mision("Aurora", 1000, List.of(400, 599));
        assertTrue(evaluador.puedeDespegar(mision));
    }

    @Test
    void rechazaCargaSuperiorAlLimite() {
        var mision = new Mision("Aurora", 1000, List.of(400, 601));
        assertFalse(evaluador.puedeDespegar(mision));
    }

    @Test
    void rechazaPesoNegativoConExcepcion() {
        var mision = new Mision("Aurora", 1000, List.of(400, -1));
        assertThrows(IllegalArgumentException.class, () -> evaluador.puedeDespegar(mision));
    }

    @Test
    void rechazaCapacidadCeroONegativaConExcepcion() {
        var misionCero = new Mision("Aurora", 0, List.of(100));
        var misionNegativa = new Mision("Aurora", -50, List.of(100));

        assertThrows(IllegalArgumentException.class, () -> evaluador.puedeDespegar(misionCero));
        assertThrows(IllegalArgumentException.class, () -> evaluador.puedeDespegar(misionNegativa));
    }

    @Test
    void aceptaListaDeCargasVaciaSiCapacidadEsPositiva() {
        var mision = new Mision("Aurora", 1000, List.of());
        assertTrue(evaluador.puedeDespegar(mision));
    }

    @Test
    void evitaDesbordamientoConPesosGrandes() {
        var mision = new Mision("Titan", Integer.MAX_VALUE, List.of(Integer.MAX_VALUE, 1));
        assertFalse(evaluador.puedeDespegar(mision));
    }    
}
