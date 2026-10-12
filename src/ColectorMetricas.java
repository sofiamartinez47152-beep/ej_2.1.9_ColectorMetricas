import java.util.HashMap;
import java.util.Map;

public class ColectorMetricas {
    //Atributo estático privado que almacena la única instancia
    private static ColectorMetricas instanciaUnica;
    //Estructura para almacenar las métricas
    private Map<String, Integer> metricas;
    //Constructor privado para evitar que usen 'new ColectorMetricas()' afuera
    private ColectorMetricas(){
        this.metricas = new HashMap<>();
        System.out.println("\nColector de métricas inicializado en memoria.");
    }
    //Metodo estático de acceso público
    public static ColectorMetricas getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new ColectorMetricas();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Metodo para registrar incrementos
    public void registrarMetrica(String nombreMetrica){
        //Si ya existe, le sumamos 1, pero si no existe, arranca en 1
        metricas.put(nombreMetrica, metricas.getOrDefault(nombreMetrica,0)+1);
        System.out.println("Métrica registrada: [" +nombreMetrica+ "] -> Total actual: " +metricas.get(nombreMetrica));
    }
    //Metodo de exportación que devuelve un resumen
    public void mostrarResumen(){
        System.out.println("\nRESUMEN CONSOLIDADO DE MÉTRICAS");
        for(Map.Entry<String, Integer> entry: metricas.entrySet()){
            System.out.println("• " +entry.getKey()+ ": " +entry.getValue()+ " ejecuciones");
        }
    }
}
