package Ejercicio_1;
public class Contador {

    private int valor;

    public Contador() {
        this.valor = 0;
    }
    
    public synchronized void incrementar() {
        valor++;
        System.out.println("[" + Thread.currentThread().getName() + 
                          "] Incrementó el contador a: " + valor);
    }
   
    public synchronized int getValor() {
        return valor;
    }
}

class HiloContador implements Runnable {
    private Contador contador;
    private int numIncrementos;
    private String nombre;

     
    public HiloContador(Contador contador, int numIncrementos, String nombre) {
        this.contador = contador;
        this.numIncrementos = numIncrementos;
        this.nombre = nombre;
    }
    
    @Override
    public void run() {
        System.out.println("[" + nombre + "] Iniciado  Prioridad: " + 
                          Thread.currentThread().getPriority());
        
        for (int i = 0; i < numIncrementos; i++) {
            contador.incrementar();
            
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                System.err.println("[" + nombre + "] Interrumpido: " + e.getMessage());
            }
        }
        
        System.out.println("[" + nombre + "] Acabado. Completó " + 
                          numIncrementos + " incrementos.");
    }
}

