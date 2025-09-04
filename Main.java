import java.util.Scanner;
	public class Main{	
		public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite uma idade: ");
		int idade = scanner.nextInt();
		String id = scanner.nextLine();

		System.out.println("Digite seu nome: ");
		String nome = scanner.nextLine();

		System.out.println("Digite seu cpf: ");
		String cpf = scanner.nextLine();
		
		scanner.close();

		System.out.println("Sua idade e " + idade);
		System.out.println("Seu nome e " + nome);
		System.out.println("E seu cpf e " + cpf);
	}
}