package uninter;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		// Exibe o menu de opções para o usuário

		// Inicializa um objeto Scanner para ler a entrada do usuário a partir do console
		Scanner teclado = new Scanner(System.in);

		// Declara variáveis para armazenar o tipo de moeda, o valor e a opção escolhida
		String moeda;
		double valor;
		int opcao = Principal.validarOpcao(teclado);

		// Inicia um loop while que continua executando enquanto a opção não for 4 (Encerrar)
		while (opcao != 5) {
			
			// Usa um switch case para processar a opção escolhida pelo usuário
			switch(opcao) {

			case 1: 
				// Adiciona moeda. Solicita tipo e valor da moeda
					System.out.println("Qual moeda quer adicionar? (Real, Dolar, Euro)");
					moeda = teclado.next();
					System.out.println("Quanto quer adicionar?");

					valor = Principal.validarValor(teclado);
					
					// Usa um switch case para adicionar a moeda escolhida
					switch (moeda.toLowerCase()) {			

					case "real":
						Cofrinho.adicionar(new Real(valor));
						break;

					case "dolar":
						Cofrinho.adicionar(new Dolar(valor));
						break;

					case "euro":
						Cofrinho.adicionar(new Euro(valor));
						break;

					default:
						System.out.println("Essa não é uma moeda válida! Tente denovo!");
						continue;
					}
					break;

			case 2:
				// Remove a moeda. Solicita tipo e valor da moeda a ser removida
					System.out.println("Qual moeda quer remover?");
					moeda = teclado.next();
					moeda = moeda.toLowerCase(); // Faz o que foi digitado ficar em minúsculo para evitar erros

					System.out.println("Quanto quer remover?");
					valor = Principal.validarValor(teclado);
					// Chama o método remover do Cofrinho. Se a remoção falhar, sai do switch case
					if (!Cofrinho.remover(moeda, valor)) {
						break;
				}
					break;

			case 3:
				// Lista moedas e exibe o valor total convertido para reais
				Cofrinho.listagemMoedas();
				break;
				
			case 4:
				// Converte tudo para real
				System.out.printf("Total convertido em reais: R$%.2f\n", Cofrinho.totalConvertido());
				break;
				
			default:
				// Caso padrão para opções inválidas. Solicita de novo a opção e continua o loop
				System.out.println("Opção Inválida, escolha entre 1 a 5");
				// Lê a próxima opção do usuário
				opcao = Principal.validarOpcao(teclado);
				continue;
			}
			
			// Reexibe o menu e solicita uma nova opção
			opcao = Principal.validarOpcao(teclado);
		}
	
		teclado.close();
	}
	
	// Método que pede opção e vê se é uma das esperadas (1 a 5)
	public static int validarOpcao (Scanner teclado) {
		int opcao = 0;
		
		System.out.println("\n-----Menu-----");
		System.out.println("1 - Adicionar");
		System.out.println("2 - Remover");
		System.out.println("3 - Listar");
		System.out.println("4 - Total em Reais");
		System.out.println("5 - Encerrar");
		System.out.println("--------------");
		
		try {
			opcao = teclado.nextInt();			
		}
		
		catch (Exception e) {
			System.out.println("Isso não é um número válido!");
			teclado.next();
			opcao = 0;	
		}
		return opcao;
	}
	
	// Método que verifica se o valor inserido é válido
	public static double validarValor (Scanner teclado) {
		double valor = 0;
		boolean valorValido = false;

		while (!valorValido) {

			try {
				valor = teclado.nextDouble();

				if (valor <= 0) {		
					throw new MenorQueUmException("Valor inválido, digite um número maior que zero!");
				}
				valorValido = true;
			}

			catch (MenorQueUmException e) {
				System.out.println("Erro: " + e.getMessage());
				valor = 0 ;
			}

			catch (Exception e) {
				System.out.println("Isso não é um valor válido!");
				teclado.next();
				valor = 0;	
			}

		}
		return valor;
	} 
}