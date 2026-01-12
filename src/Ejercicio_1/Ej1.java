package Ejercicio_1;

public class Ej1 {
    
    public static void main(String[] args) {
        System.out.println("EJ 1:    CONTADOR COMPARTIDO CON HILOS \n");
        
        Contador contadorCompartido = new Contador();
        
        final int INCREMENTOS_POR_HILO = 5;
        
        Thread hilo1 = new Thread(
            new HiloContador(contadorCompartido, INCREMENTOS_POR_HILO, "Hilo-1"),
            "Hilo-1"
        );
        
        Thread hilo2 = new Thread(
            new HiloContador(contadorCompartido, INCREMENTOS_POR_HILO, "Hilo-2"),
            "Hilo-2"
        );
        
        Thread hilo3 = new Thread(
            new HiloContador(contadorCompartido, INCREMENTOS_POR_HILO, "Hilo-3"),
            "Hilo-3"
        );
        
        // prioridades de los hilos
        hilo1.setPriority(Thread.MIN_PRIORITY);   
        hilo2.setPriority(Thread.NORM_PRIORITY);   
        hilo3.setPriority(Thread.MAX_PRIORITY);    
        
        System.out.println("Creando " + 3 + " hilos con " + 
                          INCREMENTOS_POR_HILO + " incrementos cada uno.");
        System.out.println("Valor esperado final: " + (3 * INCREMENTOS_POR_HILO));
        System.out.println("\n--- INICIANDO HILOS ---\n");
        
        long tiempoInicio = System.currentTimeMillis();
        
        // Iniciar los hilos
        hilo1.start();
        hilo2.start();
        hilo3.start();
        
        // Esperar a que todos los hilos terminen
        try {
            System.out.println("\n[PRINCIPAL] Esperando a que los hilos acaben\n");
            hilo1.join();
            hilo2.join();
            hilo3.join();
        } catch (InterruptedException e) {
            System.err.println("Error al esperar hilos: " + e.getMessage());
        }
        
        long tiempoFin = System.currentTimeMillis();
        long duracion = tiempoFin - tiempoInicio;
        
        System.out.println("\n   TODOS LOS HILOS ACABARON   ");
        System.out.println("\n    RESULTADOS   ");
        System.out.println("  ==============");
        System.out.println("Valor final del contador: " + contadorCompartido.getValor());
        System.out.println("Valor esperado: " + (3 * INCREMENTOS_POR_HILO));
        System.out.println("Tiempo de ejecución: " + duracion + " ms");
        
        // Verificar si el resultado es correcto
        int valorEsperado = 3 * INCREMENTOS_POR_HILO;
        if (contadorCompartido.getValor() == valorEsperado) {
            System.out.println("\nSINCRONIZACIÓN CORRECTA: El valor es el esperado.");
        } else {
            System.out.println("\nERROR: El valor no coincide (condición de carrera).");
        }
        
        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}

