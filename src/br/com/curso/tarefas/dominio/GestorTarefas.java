package br.com.curso.tarefas.dominio;

import java.util.ArrayList;
import java.util.List;

public class GestorTarefas {

    private List<Tarefa> tarefas = new ArrayList<>();

    public void adicionarTarefa(Tarefa tarefa) {
        tarefas.add(tarefa);
    }

    public int obterQuantidadeTarefas() {
        return tarefas.size();
    }

    public void iniciarTarefasPendentes() {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.estaPendente()) {
                tarefa.iniciar();
            }
        }
    }

    public void exibirTarefasDoResponsavel(String matricula) {
        for (Tarefa tarefa : tarefas) {
            if (tarefa.possuiResponsavel(matricula)) {
                System.out.println(tarefa.obterTitulo());
            }
        }
    }
}
