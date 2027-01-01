import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class vendasVIEW extends JFrame {

    private DefaultTableModel modelo;

    public vendasVIEW() {
        setTitle("Vendas");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel(
            new String[]{"ID", "Nome", "Valor", "Status"}, 0);

        JTable tabela = new JTable(modelo);
        tabela.setDefaultEditor(Object.class, null);

        JButton voltar = new JButton("Voltar");
        voltar.addActionListener(e -> dispose());

        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(voltar, BorderLayout.SOUTH);

        carregarVendas();
    }

    private void carregarVendas() {
        try {
            ProdutosDAO dao = new ProdutosDAO();

            for (ProdutosDTO produto : dao.listarProdutosVendidos()) {
                modelo.addRow(new Object[]{
                    produto.getId(),
                    produto.getNome(),
                    produto.getValor(),
                    produto.getStatus()
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
            new vendasVIEW().setVisible(true));
    }
}