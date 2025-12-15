package uninter;

public class Dolar extends Moeda{
	private double taxaCambio = 6.35;
	
	public Dolar(double valor) {
		this.valor = valor;
		this.setNome("Dolar");
	}

	@Override
	public double converter(){
		double valor = this.getValor() * taxaCambio;
		return valor;
	}
	
	public double getTaxaCambio() {
		return taxaCambio;
	}

	public void setTaxaCambio(double taxaCambio) {
		this.taxaCambio = taxaCambio;
	}
}