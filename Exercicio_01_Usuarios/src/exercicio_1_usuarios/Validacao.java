package exercicio_1_usuarios;

public class Validacao {

	public static void validarNome(String nome) {
		if (nome == null || nome.isBlank()) {
			throw new IllegalArgumentException("Erro: o nome não pode ser nulo ou vazio.");
		}
	}

	public static void validarEmail(String email) {
		String regexEmail = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

		if (email == null || !email.matches(regexEmail)) {
			throw new IllegalArgumentException("Erro: e-mail inválido.");
		}
	}
}