/**
 * Classe que implementa Runnable para exibir mensagens personalizadas
 * com intervalo de 2 segundos entre cada mensagem.
 */
public class MensagemThread implements Runnable {
    
    @Override
    public void run() {
        try {
            System.out.println("Thread Mensagem iniciada!");
            
            String[] mensagens = {
                "Mensagem 1",
                "Mensagem 2", 
                "Mensagem 3",
                "Mensagem 4",
                "Mensagem 5",
                "Mensagem 6",
                "Mensagem 7",
                "Mensagem 8",
                "Mensagem 9",
                "Mensagem 10"
            };
            
            for (String mensagem : mensagens) {
                System.out.println("Mensagem: " + mensagem);
                Thread.sleep(2000); // Pausa de 2 segundos
            }
            
            System.out.println("Thread Mensagem finalizada!");
            
        } catch (InterruptedException e) {
            System.out.println("Thread Mensagem foi interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}