package lista4;

/**representa um animal e seus metodos basicos
 * 
 */

public class Animal {
	private String nome;
	private int idade;

	
	/**
	 * método construtor do animal 
	 * @param nome
	 * @param idade
	 */
	public Animal(String nome, int idade) {

		this. nome = nome;
		this.idade = idade;

	}
	
	/**
	 * metodo get da variavel nome
	 * @return nome
	 */
	protected String getnome() {

		return nome;

	}

	/**
	 * @metodo set da variavel nome
	 * @param nome
	 */
	protected void setnome(String nome) {

		this.nome = nome;

	}
	
	/**
	 * metodo responsavel por mostrar que o animal esta emitindo um som
	 */

	public void emitirsom() {

		System.out.println("O animal está emitindo um som!"); 

	}

}
