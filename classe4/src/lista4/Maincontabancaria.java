package lista4;

public class Maincontabancaria {

	public static void main(String[] args) {

		ContaCorrente c = new ContaCorrente(140,"a547g",699);
		ContaPoupanca x = new ContaPoupanca(0.6,"b157",244);

		c.sacar(740);
		x.sacar(750);

		x.calcularNoSaldo(694);

		c.depositar(578);
		x.depositar(324);

		c.checarConta();
		x.checarconta();


	}

}
