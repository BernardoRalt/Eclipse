package lista4;

/**
 * representa uma classe ingresso camarote, deriva da classe ingresso
 */
public class IngressoCamarote extends IngressoVIP {

	private String localização;
	
	
	/**
	 * metodo contrutor da classe ingresso camarote
	 * @param valor
	 * @param valorAdicional
	 * @param localização
	 */
	public IngressoCamarote(double valor, double valorAdicional, String localização) {
		
		super(valor,valorAdicional);
		
		this.localização = localização;
		
	}
	
	/**
	 * metodo responsavel por imprimir o valor do ingresso e a localização
	 */
	public void imprimirvalor() {
		
		System.out.println("ingresso camarote "+localização+" valor: R$"+(this.valor + this.valorAdicional));
		
		
	}
	


}
