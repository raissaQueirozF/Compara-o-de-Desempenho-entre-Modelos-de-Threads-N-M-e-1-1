import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ModelNM {

    public static void main(String[] args) {
        // Quantidade total de tarefas (threads de usuário)
        int[] numTarefas = {10, 100, 500, 1000};

        // Tamanho fixo do pool (threads reais do sistema)
        int tamanhoPool = 4;

        System.out.println("=== Modelo N:M (ExecutorService com pool fixo) ===");
        System.out.println("Threads no pool: " + tamanhoPool);
        System.out.println("---------------------------------------------");

        for (int n : numTarefas) {
            long inicio = System.currentTimeMillis();

            // Cria o pool fixo de M threads
            ExecutorService executor = Executors.newFixedThreadPool(tamanhoPool);

            // Envia N tarefas para execução
            for (int i = 0; i < n; i++) {
                executor.execute(new SimpleTask(i));
            }

            // Encerra o pool após todas as tarefas terminarem
            executor.shutdown();
            try {
                // Aguarda até todas as tarefas concluírem (tempo máximo: 10 minutos)
                executor.awaitTermination(10, TimeUnit.MINUTES);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            long fim = System.currentTimeMillis();
            long tempoTotal = fim - inicio;

            System.out.println("N = " + n + " tarefas -> Tempo total: " + tempoTotal + " ms");
        }

        System.out.println("---------------------------------------------");
        System.out.println("Simulação do modelo N:M concluída!");
    }
}
