package lista4;
/**
 * representa uma conta poupança que deriva da classe conta bancaria 
 */
public class ContaPoupanca extends ContaBancaria {

	private double taxaDeRendimento;


	/**
	 * metodo construtor da conta da poupança
	 * @param taxaDeRendimento
	 * @param numeroDeConta
	 * @param saldo
	 */
	public ContaPoupanca(double taxaDeRendimento, String numeroDeConta, double saldo) {

		super(numeroDeConta, saldo);

		this.taxaDeRendimento = taxaDeRendimento;

	}

	/**
	 * metodo get da variavel taxa de rendimento 
	 * @return
	 */
	public double gettaxaDeRendimento() {

		return this.taxaDeRendimento;

	}
	/**
	 * metodo set da variavel taxa de rendimento
	 * @param taxaDeRendimento
	 */

	public void settaxaDeRendimento(double taxaDeRendimento) {

		this.taxaDeRendimento = taxaDeRendimento;

	}

	/**
	 * metodo responsavel por calcular o saldo da conta, junto com a taxa de rendimento da conta
	 * @param taxaDeRendimento
	 */
	public void calcularNoSaldo(double taxaDeRendimento) {

		this.setsaldo(this.getsaldo()*taxaDeRendimento);

	}
	/**
	 * metodo responsavel por imprimir as informações da conta
	 */

	public void checarconta() {

		super.checarconta();
		System.out.println("Taxa De Rendimento atual: "+this.taxaDeRendimento);

	}



}
