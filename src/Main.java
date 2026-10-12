public class Main {
    public static void main(String[] args){
        // Obtenemos el colector centralizado
        ColectorMetricas interceptorRed = ColectorMetricas.getInstance();

        // Simulamos tráfico llegando desde diferentes partes del sistema
        interceptorRed.registrarMetrica("/api/usuarios");
        interceptorRed.registrarMetrica("/api/productos");

        ColectorMetricas otroComponente = ColectorMetricas.getInstance();
        otroComponente.registrarMetrica("/api/usuarios"); // Vuelven a consultar usuarios
        otroComponente.registrarMetrica("/api/login");

        // Mostramos el resumen consolidado de todo el sistema
        otroComponente.mostrarResumen();

        // Comprobamos que ambos son la misma instancia
        System.out.println("\nComprobando que solo exista una instancia...");
        System.out.println("¿Es la misma instancia global?: " + (interceptorRed == otroComponente));
    }
}
