package lista4;
/**
 * metodo responsavel  por demonstrar um ingresso
 */
public class Ingresso {

	protected double valor;


	/**
	 * metodo construtor da classe ingresso
	 * @param valor
	 */
	public Ingresso(double valor) {

		this.valor = valor;

	}

	/**
	 * metodo responsavel por mostrar o valor do ingresso
	 */
	public void imprimirValor() {

		System.out.println("valor do ingresso: "+valor );

	}



}
