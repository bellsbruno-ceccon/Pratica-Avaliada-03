package exercicio_02_sistema;

public class TestaCarros {

	public static void criarCarroEletrico(String modelo, int velocidade, int bateria, int aceleracao) {

		try {

			CarroEletrico carro = new CarroEletrico(modelo, velocidade, bateria);

			carro.acelerar(aceleracao);

			System.out.println("Modelo: " + carro.getModelo());
			System.out.println("Velocidade atual: " + carro.getVelocidade() + " km/h");
			System.out.println("Bateria restante: " + carro.getNivelBateria() + "%");

		} catch (IllegalArgumentException e) {

			System.out.println(e.getMessage());

		}

		System.out.println();
	}

	// ==========================
	// TESTE 1
	// ==========================
	public static void testarAceleracaoValida() {

		System.out.println("========================================");
		System.out.println("TESTE 1 - ACELERAÇÃO VÁLIDA");
		System.out.println("========================================");

		System.out.println("Entrada:");
		System.out.println("Modelo: Tesla Model 3");
		System.out.println("Velocidade inicial (km/h): 0");
		System.out.println("Bateria (%): 20");
		System.out.println("Aceleração (km/h): 30");

		System.out.println();
		System.out.println("Saída:");

		criarCarroEletrico("Tesla Model 3", 0, 20, 30);
	}

	// ==========================
	// TESTE 2
	// ==========================
	public static void testarAceleracaoInvalida() {

		System.out.println("========================================");
		System.out.println("TESTE 2 - ACELERAÇÃO INVÁLIDA");
		System.out.println("========================================");

		System.out.println("Entrada:");
		System.out.println("Modelo: Tesla Model 3");
		System.out.println("Velocidade inicial (km/h): 0");
		System.out.println("Bateria (%): 80");
		System.out.println("Aceleração (km/h): -10");

		System.out.println();
		System.out.println("Saída:");

		criarCarroEletrico("Tesla Model 3", 0, 80, -10);
	}

	// ==========================
	// TESTE 3
	// ==========================
	public static void testarBateriaInsuficiente() {

		System.out.println("========================================");
		System.out.println("TESTE 3 - BATERIA INSUFICIENTE");
		System.out.println("========================================");

		System.out.println("Entrada:");
		System.out.println("Modelo: Tesla Model 3");
		System.out.println("Velocidade inicial (km/h): 0");
		System.out.println("Bateria (%): 10");
		System.out.println("Aceleração (km/h): 20");

		System.out.println();
		System.out.println("Saída:");

		criarCarroEletrico("Tesla Model 3", 0, 10, 20);
	}

	// ==========================
	// TESTE 4
	// ==========================
	public static void testarBateriaNegativa() {

		System.out.println("========================================");
		System.out.println("TESTE 4 - BATERIA NEGATIVA");
		System.out.println("========================================");

		System.out.println("Entrada:");
		System.out.println("Modelo: Tesla Model 3");
		System.out.println("Velocidade inicial (km/h): 0");
		System.out.println("Bateria (%): -5");

		System.out.println();
		System.out.println("Saída:");

		criarCarroEletrico("Tesla Model 3", 0, -5, 20);
	}

	// ==========================
	// TESTE 5
	// ==========================
	public static void testarBateriaAcimaDe100() {

		System.out.println("========================================");
		System.out.println("TESTE 5 - BATERIA ACIMA DE 100");
		System.out.println("========================================");

		System.out.println("Entrada:");
		System.out.println("Modelo: Tesla Model 3");
		System.out.println("Velocidade inicial (km/h): 0");
		System.out.println("Bateria (%): 120");

		System.out.println();
		System.out.println("Saída:");

		criarCarroEletrico("Tesla Model 3", 0, 120, 20);
	}

	public static void main(String[] args) {

		testarAceleracaoValida();

		testarAceleracaoInvalida();

		testarBateriaInsuficiente();

		testarBateriaNegativa();

		testarBateriaAcimaDe100();

	}

}