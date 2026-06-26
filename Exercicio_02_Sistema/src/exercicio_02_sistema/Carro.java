package exercicio_02_sistema;

public class Carro {

	private String modelo;
	private int velocidade;

	public Carro(String modelo, int velocidade) {
		this.modelo = modelo;
		this.velocidade = velocidade;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(int velocidade) {
		this.velocidade = velocidade;
	}

	public void acelerar(int valor) {
		velocidade += valor;
	}

	public void visualizar() {
		System.out.println("Modelo: " + modelo);
		System.out.println("Velocidade: " + velocidade + " km/h");
	}
}