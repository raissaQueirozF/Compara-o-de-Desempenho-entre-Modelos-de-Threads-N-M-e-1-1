import java.util.ArrayList;
import java.util.List;

public class Model1to1 {

    public static void main(String[] args) {
        int[] numTarefas = {10, 100, 500, 1000};

        System.out.println("=== Modelo 1:1 (Thread direta) ===");
        System.out.println("---------------------------------------------");

        for (int n : numTarefas) {
            long inicio = System.currentTimeMillis();

            List<Thread> threads = new ArrayList<>();

            // Cria e inicia N threads reais
            for (int i = 0; i < n; i++) {
                Thread t = new Thread(new SimpleTask(i));
                threads.add(t);
                t.start();
            }

            // Espera todas terminarem (join)
            for (Thread t : threads) {
                try {
                    t.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            long fim = System.currentTimeMillis();
            long tempoTotal = fim - inicio;

            System.out.println("N = " + n + " tarefas -> Tempo total: " + tempoTotal + " ms");
        }

        System.out.println("---------------------------------------------");
        System.out.println("Simulação do modelo 1:1 concluída!");
    }
}
