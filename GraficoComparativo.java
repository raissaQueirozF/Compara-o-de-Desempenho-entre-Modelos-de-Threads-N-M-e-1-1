import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.io.File;
import java.io.IOException;

public class GraficoComparativo extends JFrame {

    public GraficoComparativo() {
        setTitle("Comparação de Desempenho - Modelos de Threads");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // === 1️⃣ Dataset (dados da tabela) ===
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        // 🔸 Dados do Modelo 1:1
        dataset.addValue(27, "Modelo 1:1", "10 tarefas");
        dataset.addValue(61, "Modelo 1:1", "100 tarefas");
        dataset.addValue(233, "Modelo 1:1", "500 tarefas");
        dataset.addValue(462, "Modelo 1:1", "1000 tarefas");

        // 🔹 Dados do Modelo N:M
        dataset.addValue(66, "Modelo N:M", "10 tarefas");
        dataset.addValue(401, "Modelo N:M", "100 tarefas");
        dataset.addValue(1968, "Modelo N:M", "500 tarefas");
        dataset.addValue(3880, "Modelo N:M", "1000 tarefas");

        // === 2️⃣ Criação do gráfico ===
        JFreeChart chart = ChartFactory.createBarChart(
                "Comparação de Desempenho entre Modelos de Threads",
                "Quantidade de Tarefas",
                "Tempo Total (ms)",
                dataset
        );

        // === 3️⃣ Exibir o gráfico na tela ===
        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);

        // === 4️⃣ (Opcional) Salvar o gráfico como imagem ===
        try {
            ChartUtils.saveChartAsPNG(new File("grafico_threads.png"), chart, 800, 600);
            System.out.println("Gráfico salvo como 'grafico_threads.png' na pasta do projeto!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GraficoComparativo frame = new GraficoComparativo();
            frame.setVisible(true);
        });
    }
}
