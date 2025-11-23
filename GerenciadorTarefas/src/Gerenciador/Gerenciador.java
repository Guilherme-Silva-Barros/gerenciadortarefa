package Gerenciador;

import java.util.ArrayList;

public class Gerenciador {

	ArrayList<Tarefas> tarefas = new ArrayList<>();

	public void adicionar(Tarefas tarefa) {
		tarefas.add(tarefa);
		System.out.println("\nTarefa adicionada :)");
	}

	public Tarefas buscarTa(String titulo) {
		for (Tarefas t : tarefas) {
			if (t.getTitulo().equalsIgnoreCase(titulo.trim())) {
				return t;
			}
		}
		return null;
	}

	public void remover(String titulo) {
		for (Tarefas remover : tarefas) { // crio um objeto [remover]baseado na classe Tarefas que vai receber os
											// elementos do ArrayList tarefas
			if (remover.getTitulo().equalsIgnoreCase(titulo)) {
				tarefas.remove(remover);
				System.out.println("Tarefa excluida");
				return;
			}

		}
	}

	public void atualizar(String AntigoTitulo, String novoTitulo, String novaDesc, String novaDat) {
		for (Tarefas t : tarefas) {
			if (t.getTitulo().equalsIgnoreCase(AntigoTitulo)) {
				t.setTitulo(novoTitulo);
				t.setDescricao(novaDesc);
				t.setDataEntrega(novaDat);

				System.out.println("Tarefa atualizada");
				return;
			}
		}
		System.out.println("Tarefa não encontrada!");
	}

	public void listar() {
		if (tarefas.isEmpty()) {// isEmpty verifica se há objetos na lista
			System.out.println("Lista de tarefas vazia");
		} else {
			System.out.println("Tarefas: ");
			for (Tarefas t : tarefas) {
				System.out.println(t);
			}
		}
	}

}
