import java.util.Scanner;
	public class Calculadora{
		public static void main(String[] args){
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Menu");
		System.out.println("1 - Adição ");
		System.out.println("2 - Subtração ");
		System.out.println("3 - Multiplicação ");
		System.out.println("4 - Divisão");
		String operador = scanner.nextLine();

		System.out.println("Digite o primeiro numero: ");
		double num1 = scanner.nextDouble();
		
		System.out.println("Digite o segundo numero: ");
		double num2 = scanner.nextDouble();

		double resultado;

		if(operador.equals ("1")){
		resultado = num1 + num2;
		System.out.println("Resultado fica: " + resultado);
}

		if(operador.equals ("2")){
		resultado = num1 - num2;
		System.out.println("Resultado fica: " + resultado);
}
		
		if(operador.equals ("3")){
		resultado = num1 * num2;
		System.out.println("Resultado fica: " + resultado);
}

		if(operador.equals ("4")){
		  if(num2 != 0) {
		    resultado = num1 / num2;
		    System.out.println("Resultado fica: " + resultado);
		  }
		  else {
 		    System.out.println("Não da pra dividir por 0 bobinho");
		  }
}		
		scanner.close();
	}
}