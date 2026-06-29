package exercicio_03_notificacoes;

public class TestaNotificacoes {

	public static void criarNotificacao(String tipo, String destinatario, String mensagem) {

		try {

			Notificacao notificacao;

			if (tipo.equalsIgnoreCase("Email")) {
				notificacao = new NotificacaoEmail(destinatario);

			} else if (tipo.equalsIgnoreCase("SMS")) {
				notificacao = new NotificacaoSMS(destinatario);

			} else {
				throw new IllegalArgumentException("Erro: tipo de notificação inexistente.");
			}

			notificacao.enviar(mensagem);

		} catch (IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}

		System.out.println();
	}

	// ==========================
	// TESTE 1
	// ==========================
	public static void testarEmailValido() {

		System.out.println("========== TESTE 1 ==========");
		System.out.println("Entrada:");
		System.out.println("Tipo: Email");
		System.out.println("Destinatário: ana@email.com");
		System.out.println("Mensagem: Bem-vindo ao sistema");
		System.out.println();

		System.out.println("Saída:");
		criarNotificacao("Email", "ana@email.com", "Bem-vindo ao sistema");
	}

	// ==========================
	// TESTE 2
	// ==========================
	public static void testarSmsValido() {

		System.out.println("========== TESTE 2 ==========");
		System.out.println("Entrada:");
		System.out.println("Tipo: SMS");
		System.out.println("Destinatário: 11988887777");
		System.out.println("Mensagem: Seu código é 1234");
		System.out.println();

		System.out.println("Saída:");
		criarNotificacao("SMS", "11988887777", "Seu código é 1234");
	}

	// ==========================
	// TESTE 3
	// ==========================
	public static void testarMensagemVazia() {

		System.out.println("========== TESTE 3 ==========");
		System.out.println("Entrada:");
		System.out.println("Tipo: Email");
		System.out.println("Destinatário: ana@email.com");
		System.out.println("Mensagem: ");
		System.out.println();

		System.out.println("Saída:");
		criarNotificacao("Email", "ana@email.com", "");
	}

	// ==========================
	// TESTE 4
	// ==========================
	public static void testarDestinatarioVazio() {

		System.out.println("========== TESTE 4 ==========");
		System.out.println("Entrada:");
		System.out.println("Tipo: SMS");
		System.out.println("Destinatário: ");
		System.out.println("Mensagem: Mensagem teste");
		System.out.println();

		System.out.println("Saída:");
		criarNotificacao("SMS", "", "Mensagem teste");
	}

	// ==========================
	// TESTE 5
	// ==========================
	public static void testarTipoInexistente() {

		System.out.println("========== TESTE 5 ==========");
		System.out.println("Entrada:");
		System.out.println("Tipo: WhatsApp");
		System.out.println("Destinatário: 11988887777");
		System.out.println("Mensagem: Mensagem teste");
		System.out.println();

		System.out.println("Saída:");
		criarNotificacao("WhatsApp", "11988887777", "Mensagem teste");
	}

	public static void main(String[] args) {

		testarEmailValido();

		testarSmsValido();

		testarMensagemVazia();

		testarDestinatarioVazio();

		testarTipoInexistente();
	}
}