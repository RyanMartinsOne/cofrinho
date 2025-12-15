package uninter;

public class Real extends Moeda{	
	
	public Real(double valor) {
		this.valor = valor;
		this.setNome("Real");
		}

	@Override
	public double converter() {
		return valor;
	}

}