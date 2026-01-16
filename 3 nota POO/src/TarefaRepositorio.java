import java.util.ArrayList;
import java.util.List;

public class TarefaRepositorio {

    private List<Tarefa> tarefas;

    public TarefaRepositorio() {
        tarefas = new ArrayList<>();
    }

    public void adicionar(Tarefa t) {
        if (t == null || t.getTitulo().isEmpty()) {
            throw new IllegalArgumentException("Título não pode ser vazio!");
        }
        tarefas.add(t);
    }

    // Cópia defensiva
    public List<Tarefa> listar() {
        return new ArrayList<>(tarefas);
    }

    public void atualizarStatus(int indice, boolean concluida) {
        if (indice >= 0 && indice < tarefas.size()) {
            tarefas.get(indice).setConcluida(concluida);
        }
    }
}

