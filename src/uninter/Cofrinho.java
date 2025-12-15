package uninter;

import java.util.ArrayList;
import java.util.Iterator;

public class Cofrinho {
	// Lista estática para armazenar todas as moedas no cofrinho
	private static ArrayList<Moeda> listaMoedas = new ArrayList<>();


	// Método para adicionar uma moeda ao cofrinho.
	public static void adicionar(Moeda m) {

		boolean existe = false;
		// Itera sobre as moedas existentes para verificar se uma do mesmo tipo já existe
		for (Moeda moeda : listaMoedas) { 
			if (moeda.getNome().equalsIgnoreCase(m.getNome())) { // Busca se há uma moeda de mesmo nome para adicionar o valor a ela
				double valorAnterior = moeda.getValor(); 
				double valorNovo = valorAnterior + m.getValor(); 
				moeda.setValor(valorNovo);
				System.out.println(m.getNome() + " Foi adicionado! Total novo: $" + valorNovo);
				existe = true;
			}
		}
		// Se a moeda não existir a adiciona na lista
		if (!existe) {
			listaMoedas.add(m);
			System.out.println(m.getNome() + " foi adicionado!");
		}
	}

	// Remove um valor específico de uma moeda existente
	public static boolean remover(String moeda, double valor) {

		Iterator<Moeda> it = listaMoedas.iterator();

		while (it.hasNext()) {
			Moeda m = it.next();

			if (m.getNome().equalsIgnoreCase(moeda)) {
				
				// Verifica se o valor a ser removido é igual, menor ou maior que o saldo atual
				if (valor == m.getValor()) {
					it.remove(); // Remove a moeda inteira se o valor for o total
					System.out.println("Moeda removida com sucesso!");
					return true;
				}
				
				else if (valor < m.getValor()) {
					m.setValor(m.getValor()-valor); // Subtrai o valor parcial
					System.out.println("Valor removido com sucesso!");
					return true;
					
				}
				else if (valor > m.getValor()){
					System.out.println("Você não possui esse valor todo!");
					return false;
				}
			}
		}
		// Caso a moeda não seja encontrada
		System.out.println("Você não possui essa moeda!");
		return false;
	}

	// Lista todas as moedas no cofrinho usando o método info()
	public static void listagemMoedas() {
		
		if (listaMoedas.isEmpty()) {
			System.out.println("O cofrinho está vazio!");
			return;
		}

		for (Moeda m : listaMoedas) {
			m.info();
		}

	}
	// Calcula o valor total do cofrinho convertido para reais
	public static double totalConvertido() {
		double total = 0;
		// Itera sobre todas as moedas
		for (Moeda m : listaMoedas) {
			total += m.converter();
		}
		return total;
	}
}
