package exercicio_03_notificacoes;

public class Validacao {

	public static void validarMensagem(String mensagem) {
		if (mensagem == null || mensagem.isBlank()) {
			throw new IllegalArgumentException("Erro: a mensagem não pode ser nula ou vazia.");
		}
	}

	public static void validarDestinatario(String destinatario) {
		if (destinatario == null || destinatario.isBlank()) {
			throw new IllegalArgumentException("Erro: o destinatário não pode ser nulo ou vazio.");
		}

		String regexEmail = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
		String regexTelefone = "^\\(?\\d{2}\\)?\\s?9?\\d{4}-?\\d{4}$";

		if (!destinatario.matches(regexEmail) && !destinatario.matches(regexTelefone)) {
			throw new IllegalArgumentException("Erro: destinatário inválido.");
		}
	}
}