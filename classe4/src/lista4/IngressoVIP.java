package lista4;
/**
 * representa o ingresso vip, deriva da classe ingresso
 */
public class IngressoVIP extends Ingresso {

	protected double valorAdicional;

	/**
	 * metodo contrutor da classe ingresso vip
	 * @param valor
	 * @param valorAdicional
	 */
	public IngressoVIP(double valor, double valorAdicional) {

		super(valor + valorAdicional);

	}

	/**
	 * metodo responsavel por mostrar o valor do ingresso vip
	 */
	public void imprimirvalor() {
		
		System.out.println("valor do ingresso: " +this.valor);
	
	}

}
