package uninter;

public class Euro extends Moeda {
	private double taxaCambio = 6.2;

	public Euro(double valor) {
		this.valor = valor;
		this.setNome("Euro");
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