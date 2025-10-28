package lista4;

/**
 * representa uma conta corrente, ela deriva da conta conta bancaria
 */
public class ContaCorrente extends ContaBancaria {

	private	double limiteChequeEspecial;

	/**
	 * metodo contrutor da conta corrente
	 * @param limiteChequeEspecial
	 * @param numeroDeConta
	 * @param saldo
	 */
	public ContaCorrente (double limiteChequeEspecial, String numeroDeConta, double saldo) {

		super(numeroDeConta, saldo);
		this.limiteChequeEspecial = limiteChequeEspecial;

	}
	
	/**
	 *metodo get da variavel limite cheque especial 
	 * @return
	 */
	public double getlimiteChequeEspecial() {

		return this.limiteChequeEspecial;

	}
	/**
	 * metodo set da variavel limite do cheque especial
	 * @param limiteChequeEspeical
	 */

	public void setlimiteChequeEspecial(double limiteChequeEspeical) {

		this.limiteChequeEspecial = limiteChequeEspecial;

	}
	/**
	 * metodo responsavel por demonstrar um saque na conta, porem nessa classe o usuario pode sacar alem do que ele possui no saldo, ele pode sacar o saldo+mite do cheque espeicla
	 * @param quantidade
	 */

	public void sacar(int quantidade) {

		if(( this.getsaldo() + limiteChequeEspecial )- quantidade<= 0) {

			System.out.println("Saldo insuficiente");

		}else if(this.getsaldo()  - quantidade > 0) {

			this.setsaldo(this.getsaldo() - quantidade);

		}else if((this.getsaldo() + limiteChequeEspecial) - quantidade > 0) {

			this.setsaldo(0);
			
			limiteChequeEspecial = limiteChequeEspecial + (this.getsaldo() - quantidade);

		}

	}

	/**
	 * metodo responsavel por imprimir as informações da conta
	 */
	public void checarConta() {

		super.checarconta();
		System.out.println("limite Do Cheque Especial: "+ this.limiteChequeEspecial);

	}

}
