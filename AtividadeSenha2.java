package pack4;

import java.util.Scanner;

public class AtividadeSenha2 {

		public static void main(String[] args) {
			
			Scanner teclado = new Scanner(System.in);
			
			String senha = new String("");
			
			System.out.println("Digite uma senha: ");
			senha = teclado.nextLine();
			
			
			if(senhaValida(senha)) {
				System.out.println("Senha válida!");
			}else {
				System.out.println("Senha inválida!");
			}
			
			teclado.close();
		}
		
		
		private static boolean senhaValida(String senha) {
			boolean senhaValida = true;
			boolean temNumero = false;
			boolean temMinuscula = false;
			boolean temMaiuscula = false;
			
			//verifica se a senha possui 8 caractéres
			if(senha.length() < 8) {
				System.out.println("A senha deve conter no mínimo 8 caractéres!");
				senhaValida = false;
			}
			
			//verifica se tem os requisitos para uma senha valida
			for(int i=0; i<senha.length(); i++) {
				char c = senha.charAt(i);
				
				if(Character.isDigit(c)) temNumero = true;
				if(Character.isLowerCase(c)) temMinuscula = true;
				if(Character.isUpperCase(c)) temMaiuscula = true;
			}
			
			if(temNumero == false) {
				System.out.println("A senha deve conter pelo menos um número!");
				senhaValida = false;
			}
			
			if(temMinuscula == false) {
				System.out.println("A senha deve conter pelo menos uma letra minúscula!");
				senhaValida = false;
			}
			
			if(temMaiuscula == false) {
				System.out.println("A senha deve conter pelo menos uma letra maiúscula!");
				senhaValida = false;
			}
			
			//Retorna o valor boolean senhaValida
			return senhaValida;
		}
}
