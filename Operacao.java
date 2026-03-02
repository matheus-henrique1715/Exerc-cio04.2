package controller;

public class Operacao {
	public Operacao()
	{
		super();
	}
	public int fatorialDuplo(int n)
	{
		int fat;
		if (n > 0)
		{
			fat = n * fatorialDuplo(n - 2); //chamada de passo
			return fat;
		}
		else //condicao de parada
		{
			return 1;
		}
	}
}
