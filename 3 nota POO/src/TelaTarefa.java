import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

 public class TelaTarefa  extends JFrame {

    private JTextField txtTitulo, txtDescricao;
    private JTable tabela;
    private DefaultTableModel modelo;
    private TarefaRepositorio repositorio = new TarefaRepositorio();

    public TelaTarefas() {

        setTitle("Tarefas");
        setSize(50, 30);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        txtTitulo = new JTextField();
        txtDescricao = new JTextField();

        JButton btnAdd = new JButton("Adicionar");
        JButton btnStatus = new JButton("Concluir/Reabrir");

        modelo = new DefaultTableModel(
                new Object[]{"Título", "Descrição", "Status"}, 0
        );
        tabela = new JTable(modelo);

        JPanel topo = new JPanel(new GridLayout(3, 2));
        topo.add(new JLabel("Título:"));
        topo.add(txtTitulo);
        topo.add(new JLabel("Descrição:"));
        topo.add(txtDescricao);
        topo.add(btnAdd);

        add(topo, BorderLayout.NORTH);
        add(new JScrollPane(tabela), BorderLayout.CENTER);
        add(btnStatus, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> {
            try {
                repositorio.adicionar(
                        new Tarefa(txtTitulo.getText(), txtDescricao.getText())
                );
                atualizar();
                txtTitulo.setText("");
                txtDescricao.setText("");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });

        btnStatus.addActionListener(e -> {
            int i = tabela.getSelectedRow();
            if (i >= 0) {
                boolean s = repositorio.listar().get(i).isConcluida();
                repositorio.atualizarStatus(i, !s);
                atualizar();
            }
        });

        setVisible(true);
    }

    private void atualizar() {
        modelo.setRowCount(0);
        for (Tarefa t : repositorio.listar()) {
            modelo.addRow(new Object[]{
                    t.getTitulo(),
                    t.getDescricao(),
                    t.isConcluida() ? "Concluída" : "Pendente"
            });
        }
    }

    public static void main(String[] args) {
        new TelaTarefas ();
    }
}