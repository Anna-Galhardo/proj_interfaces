package aula_interfaces;

public class ObjetoCadeira {

	public static void main(String[] args) {
		CadeiraAzul cadeira1 = new CadeiraAzul();
		CadeiraAzul cadeira2 = new CadeiraAzul();
		
		System.out.println("------Cadeira1------");
		cadeira1.arrastar();
		cadeira1.girar();
		System.out.println("------Cadeira2------");
		cadeira2.levantar();
		cadeira2.empilhar();

	}

}
