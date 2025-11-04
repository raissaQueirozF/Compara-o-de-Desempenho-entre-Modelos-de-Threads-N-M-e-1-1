// Classe que representa uma tarefa simples a ser executada por uma thread
public class SimpleTask implements Runnable {

    @SuppressWarnings("unused")
    private final int id; // identificador da tarefa, apenas para exibição

    public SimpleTask(int id) {
        this.id = id;
    }

    @SuppressWarnings("unused")
    @Override
    public void run() {
        // Simulação de cálculo (trabalho de CPU)
        long soma = 0;
        for (int i = 0; i < 100_000; i++) {
            soma += i;
        }

        // Simulação de I/O (espera)
        try {
            Thread.sleep(10); // 10 milissegundos
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // (opcional) imprimir quando terminar
        // System.out.println("Tarefa " + id + " concluída. Soma = " + soma);
    }
}