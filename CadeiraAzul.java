package aula_interfaces;

public class CadeiraAzul implements Cadeira{
	@Override
	public void arrastar() {
		System.out.println("A cadeira está sendo arrastada!");
	}
	@Override
	public void levantar() {
		System.out.println("A cadeira está sendo levantada!");
	}
	@Override
	public void empilhar() {
		System.out.println("A cadeira está empilhada!");
	}
	@Override
	public void girar() {
		System.out.println("A cadeira está sendo girada!");
	}

}
