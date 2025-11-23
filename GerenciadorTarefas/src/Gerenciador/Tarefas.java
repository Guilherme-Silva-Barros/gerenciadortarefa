package Gerenciador;

public class Tarefas {

	private String titulo;
	private String descricao;
	private String dataEntrega;

	// construtor usado para criar objetos e inicializar seus atributos
	public Tarefas(String titulo, String descricao, String dataEntrega) {
		this.titulo = titulo;
		this.descricao = descricao;
		this.dataEntrega = dataEntrega;
	}

	// metodos de acesso

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getDataEntrega() {
		return dataEntrega;
	}

	public void setDataEntrega(String dataEntrega) {
		this.dataEntrega = dataEntrega;
	}

	@Override
	public String toString() {
		return "Tarefa: " + titulo + " | Descricao: " + descricao + " | Entrega: " + dataEntrega;
	}

//	metodo para retornar uma representação textual do objeto

}
