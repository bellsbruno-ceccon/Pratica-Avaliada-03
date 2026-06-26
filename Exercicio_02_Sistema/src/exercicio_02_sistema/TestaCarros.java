package exercicio_02_sistema;

public class TestaCarros {

	public static void criarCarroEletrico(String modelo, int velocidade, int bateria, int aceleracao) {

		try {
			CarroEletrico carro = new CarroEletrico(modelo, velocidade, bateria);

			System.out.println("Antes da aceleração:");
			carro.visualizar();

			System.out.println("Depois da aceleração:");
			carro.acelerar(aceleracao);
			carro.visualizar();

		} catch (IllegalArgumentException erro) {
			System.out.println(erro.getMessage());
		}

		System.out.println("--------------------------------");
	}

	public static void main(String[] args) {

		System.out.println("Teste 1 - Criação de carro elétrico e aceleração válida");
		criarCarroEletrico("Tesla Model 3", 0, 80, 10);

		System.out.println("Teste 2 - Aceleração com valor inválido");
		criarCarroEletrico("Tesla Model 3", 0, 80, 0);

		System.out.println("Teste 3 - Bateria insuficiente");
		criarCarroEletrico("Tesla Model 3", 0, 10, 20);

		System.out.println("Teste 4 - Nível de bateria negativo");
		criarCarroEletrico("Tesla Model 3", 0, -10, 5);

		System.out.println("Teste 5 - Nível de bateria acima de 100");
		criarCarroEletrico("Tesla Model 3", 0, 150, 5);
	}
}