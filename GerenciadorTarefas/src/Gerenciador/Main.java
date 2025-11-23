package Gerenciador;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		Gerenciador g = new Gerenciador();
		int op;

		do {
			System.out.println("Bem-vindo ao seu gerenciador de tarefas!!");
			System.out.println("Menu:\n1 - Adiconar\n2 - Remover\n3 - Alterar\n4 - Listar\n5 - Sair");
			op = s.nextInt();
			s.nextLine();
			switch (op) {
			case 1:
				System.out.println("Titulo: ");
				String titulo = s.nextLine();
				System.out.println("Descrição: ");
				String descricao = s.nextLine();
				System.out.println("Data de entrega: ");
				String dataEntrega = s.nextLine();

				g.adicionar(new Tarefas(titulo, descricao, dataEntrega));
				break;
			case 2:
				System.out.println("Titulo: ");
				String tDelet = s.nextLine();

				g.remover(tDelet);
				break;
			case 3:
				System.out.println("Titulo: ");
				String AntigoTitulo = s.nextLine();
				Tarefas taf = g.buscarTa(AntigoTitulo);
				if (taf == null) {
					System.out.println("tarefa não existe");
				} else {
					System.out.println("Titulo: ");
					String novoTitulo = s.nextLine();
					System.out.println("Descrição: ");
					String novaDesc = s.nextLine();
					System.out.println("Data entrega: ");
					String novaDat = s.nextLine();

					g.atualizar(AntigoTitulo, novoTitulo, novaDesc, novaDat);
				}
				break;
			case 4:
				g.listar();
				break;
			case 5:
				System.out.println("Encerrando...");
				break;
			default:
				System.out.println("Opção inválida");
				break;

			}

		} while (op != 0);
		s.close();

	}

}
