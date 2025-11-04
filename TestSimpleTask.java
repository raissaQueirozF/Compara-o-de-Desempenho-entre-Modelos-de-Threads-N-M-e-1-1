public class TestSimpleTask {
    public static void main(String[] args) {
        Thread t = new Thread(new SimpleTask(1));
        t.start();

        try {
            t.join(); // espera a thread terminar
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Tarefa simples concluída!");
    }
}