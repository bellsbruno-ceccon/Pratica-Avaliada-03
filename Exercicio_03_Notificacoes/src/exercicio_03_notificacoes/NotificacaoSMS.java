package exercicio_03_notificacoes;

public class NotificacaoSMS extends Notificacao {
	
	public NotificacaoSMS(String telefone) {
		super(telefone);
		
	}
	
	@Override
	public void enviar(String mensagem) {
		Validacao.validarMensagem(mensagem);
		System.out.println("Enviando SMS para " + getDestinatario() + " - Mensagem: ");
	}

}
