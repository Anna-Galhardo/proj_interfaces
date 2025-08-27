package aula_interfaces;

public class ObjetoComputador {

	public static void main(String[] args) {
		Gamer gamer1 = new Gamer();
		Gamer gamer2 = new Gamer();
		Gamer gamer3 = new Gamer();

		Home home1 = new Home();
		Home home2 = new Home();
		Home home3 = new Home();

		System.out.println("------GAMER1------");
		gamer1.carregandoSistema();
		gamer1.reiniciar();
		System.out.println("------GAMER2------");
		gamer2.desligar();
		System.out.println("------GAMER3------");
		gamer3.ligar();

		System.out.println("___________________________________________________");

		System.out.println("------HOME1------");
		home1.desligar();
		System.out.println("------HOME2------");
		home2.reiniciar();
		System.out.println("------HOME3------");
		home3.ligar();

	}

}
