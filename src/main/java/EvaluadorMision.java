/** Evalúa las reglas de carga de una misión. */
public class EvaluadorMision {
    // Recibe una misión y deberá devolver true si cabe o false si supera la capacidad.
    // Los datos inválidos deberán generar IllegalArgumentException: revisen el enunciado.
    public boolean puedeDespegar(Mision mision) {
        // RETO: validar capacidad y pesos, sumar cargas y comprobar el límite.
        // Esta excepción anuncia que la regla todavía no está implementada.
        // Reemplácenla al desarrollar la solución; no es un error de instalación.
        if (mision == null) {
            throw new IllegalArgumentException("La misión no puede ser nula.");
        }
        if (mision.capacidadKg() <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        long sumaCargas = 0L;
        for (int peso : mision.cargasKg()) {
            if (peso < 0) {
                throw new IllegalArgumentException("Los pesos de carga no pueden ser negativos: " + peso);
            }
            sumaCargas += peso;
        }

        return sumaCargas <= mision.capacidadKg();
    }
}
