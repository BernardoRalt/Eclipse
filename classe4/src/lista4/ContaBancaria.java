package lista4;

/**
 * esta classe representa uma conta bancaria e sua funções e atributos basicos
 */
public class ContaBancaria {

	private String numeroDeConta;
	private double saldo;



	/**
	 * metodo construtor da contabancaria
	 * @param numeroDeConta
	 * @param saldo
	 */
	public ContaBancaria(String numeroDeConta, double saldo) {

		this.numeroDeConta = numeroDeConta;
		this.saldo = saldo;
	}

	/**
	 * metodo get da variavel numero da conta
	 * @return
	 */
	protected String getnumeroDeConta() {

		return this.numeroDeConta;

	}
	/**
	 * metodo set da variavel numero da conta
	 * @param numeroDeConta
	 */
	protected void setnumeroDeConta(String numeroDeConta) {

		this.numeroDeConta = numeroDeConta;

	}
	/**
	 * metodo get da variavel saldo
	 * @return
	 */

	protected double getsaldo() {

		return this.saldo;

	}
	/**
	 * metodo set fa variavel saldo
	 * @param saldo
	 */

	protected void setsaldo(double saldo) {

		this.saldo = saldo;

	}
	/**
	 * metodo que representa o ato de sacar dinheiro, ele retira a variavel valor da variavel saldo 
	 * @param valor
	 */

	public void sacar(double valor) {

		if(saldo - valor <= 0) {

			System.out.println("Saldo insuficiente");

		}else {

			saldo-= valor;

		}
	}

	/**
	 * metodo responsavel por representar o ato de depositar, o valor depositado é somado com o saldo atual
	 */
	public void depositar(double valor) {

		saldo += valor;

	}

	/**
	 * metodo resopnsavel por mostrar as informações da cota
	 */
	public void checarconta() {

		System.out.println("numero da conta: "+ this.numeroDeConta);
		System.out.println("saldo atual: "+ this.saldo);

	}

}