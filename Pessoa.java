package aula02;



/**
 *Conceitos abordados na aula de hoje
 *- Classe - modelo para criar objetos
 *- Objeto - instancia de uma classe
 *- Encapsulamento - modificadores de acesso (public, private) para proteger os dados
 *
 * 
 */

public class Pessoa {
	//atributos
	String nome; //cadeia de caracteres
	byte idade;
	double altura;
	
	//método de teste (main)
	public static void main(String[] args) { 
		System.out.println("-- Minha classe Pessoa --");
	}
		//criando um objeto da classe pessoa
		//<classe> <objeto> = new <Classe>;
	

Pessoa marcos = new Pessoa(); //instanciar um objeto da classe Pessoa
{
	marcos.nome = "Marcos";
	marcos.idade = 21;
	marcos.altura = 1.7;
	System.out.println("Nome: " + marcos.nome);
	System.out.println("idade: " + marcos.idade);
	System.out.println("--------------");
	
	Pessoa alisson = new Pessoa();
	System.out.println("nome: " + alisson.nome);
	System.out.println("idade: " + alisson.idade);
	
	//Atribuir valores para os atributos
	alisson.nome = "Alisson";
	alisson.idade = 18;
	System.out.println("------------------");
	
	Pessoa sergio = new Pessoa();
	sergio.nome = "Sergio";
	sergio.idade = 25;
	
	int n1 = 10;
	int n2 = 20;
	int soma = n1 + n2;
	System.out.println("Soma: " + soma);
	
	
}
}

	
	
