/**
 * Classe que implementa Runnable para exibir números de 1 a 10
 * com intervalo de 1 segundo entre cada número.
 */
public class ContadorThread implements Runnable {
    
    @Override
    public void run() {
        try {
            System.out.println("Thread Contador iniciada!");
            
            for (int i = 1; i <= 10; i++) {
                System.out.println("Contador: " + i);
                Thread.sleep(1000); // Pausa de 1 segundo
            }
            
            System.out.println("Thread Contador finalizada!");
            
        } catch (InterruptedException e) {
            System.out.println("Thread Contador foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}