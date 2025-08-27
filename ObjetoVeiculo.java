package aula_interfaces;

public class ObjetoVeiculo {

	public static void main(String[] args) {
		Ferrari ferrari1 = new Ferrari();
		Ferrari ferrari2 = new Ferrari();

		System.out.println("------FERRARI 1------");
		ferrari1.ligar();
		ferrari1.manobrar();
		ferrari1.acelerar();
		System.out.println("------FERRARI 2------");
		ferrari2.desligar();
		ferrari2.engatar();
		ferrari2.frear();

	}

}
