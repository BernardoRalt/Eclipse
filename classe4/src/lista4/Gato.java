package lista4;

/**
 * classe responsavel por demonstrar um animal gato, deriva da classe animal
 */
public class Gato extends Animal{

	private int vidas;


	/**
	 * metodo contrutor da calsse gato
	 * @param nome
	 * @param idade
	 * @param vidas
	 */
	public Gato(String nome, int idade, int vidas) {

		super(nome, idade);
		this.vidas = vidas;
	}
	
	/**
	 * metodo get da variavel vidas
	 * @return
	 */
	public int getvidas() {
		
		return vidas;
		
	}
	
	/**
	 * metodo set da variavel vidas
	 * @param vidas
	 */
	public void setvidas(int vidas) {
		
		this.vidas = vidas;
		
	}
	

	/**
	 * metodo resposanvel por mostrar que o gato esta tomando banho
	 */
	public void tomarbanho() {

		System.out.println("O gato está se lambendo!");

	}
	/**
	 * metodo responsavel por tirar as vidas do gato quantidade - vidas, se for menos que 0 o gato morre em definitivo 
	 * @param quantidade
	 */
	public void perdervidas(int quantidade) {

		if(this.vidas - quantidade <= 0) {

			System.out.println("O gatinho partiu dessa para a melhor!");

		}else {

			this.vidas-=quantidade;

		}

	}
	/**
	 * metodo responsavel por mostrar que o gato esta miando
	 */
	
public void emitirsom() {
		
		System.out.println("MIAU MIAAAAAU ");
		
	}
}
