public class Tarefa {

private String titulo;
private String descricao;
private boolean concluida;

// Construtor
public Tarefa(String titulo, String descricao) {
    this.titulo = titulo;
    this.descricao = descricao;
    this.concluida = false;
    // começa como pendente
}

// Getters e Setters
public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    if (titulo != null && !titulo.trim().isEmpty()) {
        this.titulo = titulo;
    }
}

public String getDescricao() {
    return descricao;
}

public void setDescricao(String descricao) {
    this.descricao = descricao;
}

public boolean isConcluida() {
    return concluida;
}

public void setConcluida(boolean concluida) {
    this.concluida = concluida;
}

// Métodos úteis
public void concluir() {
    this.concluida = true;
}

public void reabrir() {
    this.concluida = false;
}

public String resumo() {
    return titulo + " - " + (concluida ? "Concluída" : "Pendente");
}
}
