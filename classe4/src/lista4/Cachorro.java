package lista4;

/**
 * representa um cachorro, com informações como 0nome, idade e raça
 */

public class Cachorro extends Animal {
	private String raca;

	/**
	 * metodo construtor do cachorro
	 * @param nome
	 * @param idade
	 * @param raca
	 */
	public Cachorro(String nome, int idade, String raca) {

		super(nome, idade);
		this.raca = raca;

	}
	/**
	 * metodo get da variavel raça
	 * @return raça
	 */
	public String getraca() {
		
		return raca;
		
	}
	
	/**
	 * metodo set responsavel pela raça
	 * @param raca
	 */
	public void setraca(String raca) {
		
		this.raca = raca;
		
	}
	
	/**
	 * metodo responsavel por imprimir que o cachorro esta abanando o rabo
	 */
	public void abanarrabo() {

		System.out.println("O cachorro está abanando o rabinho!");

	}
	
	/**
	 * metodo responsavel por mostrar que o cachorro esta latindo 
	 */
	public void emitirsom() {
		
		System.out.println("BARK BARK ");
		
	}

}