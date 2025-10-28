package lista4;

public class MainIngresso {

	public static void main(String[] args) {

		Ingresso a = new Ingresso(300);
		
		IngressoVIP b = new IngressoVIP(300, 160);
		
		IngressoCamarote c = new IngressoCamarote(300,160,"a1");
		
		a.imprimirValor();
		b.imprimirvalor();
		c.imprimirvalor();
		
	}

}
