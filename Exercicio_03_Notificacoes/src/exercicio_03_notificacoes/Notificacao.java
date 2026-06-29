package exercicio_03_notificacoes;

public class Notificacao {
	
	private String destinatario;
	
	public Notificacao(String destinatario) {
		Validacao.validarDestinatario(destinatario);
		this.destinatario = destinatario;
		
	}
	
	public String getDestinatario() {
		return destinatario;
	}
	
	public void setDestinatario(String destinatario) {
		Validacao.validarDestinatario(destinatario);
		this.destinatario = destinatario;
		
	}
	
	public void enviar(String mensagem) {
		Validacao.validarDestinatario(mensagem);
		System.out.println("Enviando Notificação para " + destinatario + " - Mensagem: " + mensagem);

}
}
