/**
 * Classe principal que demonstra o uso de Threads em Java.
 * Cria duas threads que executam simultaneamente:
 * - ContadorThread: exibe números de 1 a 10 com intervalo de 1 segundo
 * - MensagemThread: exibe mensagens personalizadas com intervalo de 2 segundos
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Demonstração de Threads em Java ===");
        System.out.println("Iniciando execução das threads...\n");
        
        // Criar instâncias das classes Runnable
        ContadorThread contadorRunnable = new ContadorThread();
        MensagemThread mensagemRunnable = new MensagemThread();
        
        // Criar objetos Thread passando as instâncias Runnable
        Thread contadorThread = new Thread(contadorRunnable);
        Thread mensagemThread = new Thread(mensagemRunnable);
        
        // Iniciar ambas as threads simultaneamente
        contadorThread.start();
        mensagemThread.start();
        
        try {
            // Aguardar que ambas as threads terminem
            contadorThread.join();
            mensagemThread.join();
            
            System.out.println("\n=== Todas as threads foram finalizadas ===");
            System.out.println("Programa encerrado com sucesso!");
            
        } catch (InterruptedException e) {
            System.out.println("Erro ao aguardar término das threads: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}