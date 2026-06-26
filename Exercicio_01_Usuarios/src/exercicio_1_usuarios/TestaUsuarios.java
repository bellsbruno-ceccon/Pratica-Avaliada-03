package exercicio_1_usuarios;

public class TestaUsuarios {

	public static void main(String[] args) {

		System.out.println("Teste 1 - Criação de usuário válido");
		try {
			Usuario usuario = new Usuario("Bella", "bella@email.com");
			usuario.visualizar();
		} catch (IllegalArgumentException erro) {
			System.out.println(erro.getMessage());
		}

		System.out.println();

		System.out.println("Teste 2 - Criação de administrador válido");
		try {
			Administrador administrador = new Administrador("Maria", "maria@email.com", "Total");
			administrador.visualizar();
		} catch (IllegalArgumentException erro) {
			System.out.println(erro.getMessage());
		}

		System.out.println();

		System.out.println("Teste 3 - Validação do nome");
		try {
			Usuario usuarioNomeInvalido = new Usuario("", "teste@email.com");
			usuarioNomeInvalido.visualizar();
		} catch (IllegalArgumentException erro) {
			System.out.println(erro.getMessage());
		}

		System.out.println();

		System.out.println("Teste 4 - Validação do e-mail");
		try {
			Usuario usuarioEmailInvalido = new Usuario("Carlos", "emailinvalido");
			usuarioEmailInvalido.visualizar();
		} catch (IllegalArgumentException erro) {
			System.out.println(erro.getMessage());
		}
	}
}