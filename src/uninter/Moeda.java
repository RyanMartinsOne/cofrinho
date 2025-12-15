package uninter;

public abstract class Moeda {
	protected String nome;
	protected double valor;

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getValor() {
		return valor;
	}

	public void setValor(double valor) {
		this.valor = valor;
	}


	public void info() {
		System.out.println("Moeda: " + nome);
		System.out.printf("$%.2f%n", valor); // Exibe o valor com 2 casas decimais
	}

	public abstract double converter();
}
