package exercicio_02_sistema;

public class Validacao {

	public static void validarAceleracao(int aceleracao) {

		if (aceleracao <= 0) {

			throw new IllegalArgumentException(
					"Erro: aceleração deve ser maior que zero.");
		}
	}

	public static void validarNivelBateria(int bateria) {

		if (bateria < 0 || bateria > 100) {

			throw new IllegalArgumentException(
					"Erro: bateria deve estar entre 0 e 100.");
		}
	}

	public static void validarBateriaInsuficiente(int bateria, int consumo) {

		if (consumo > bateria) {

			throw new IllegalArgumentException(
					"Erro: bateria insuficiente.");
		}
	}
}