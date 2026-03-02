package view;
import javax.swing.JOptionPane;
import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		int n;
		do
		{
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número ímpar: "));
		}
		while (n % 2 == 0);
		System.out.println("O fatorial duplo de " + n + " é igual a " + operacao.fatorialDuplo(n));
	}

}
