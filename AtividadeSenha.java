package pack4;

import java.util.Scanner;

public class AtividadeSenha {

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
			boolean temNumero = false;
			boolean temMinuscula = false;
			boolean temMaiuscula = false;
			
			//verifica se a senha possui 8 caractéres
			if(senha.length() < 8) {
				return false;
			}
			
			//verifica se tem os requisitos para uma senha valida
			for(int i=0; i<senha.length(); i++) {
				char c = senha.charAt(i);
				
				if(Character.isDigit(c)) temNumero = true;
				if(Character.isLowerCase(c)) temMinuscula = true;
				if(Character.isUpperCase(c)) temMaiuscula = true;
				
				if(temNumero && temMinuscula && temMaiuscula) return true;
			}
			
			
			//Retorna true apenas se todos os requisitos forem cumpridos
			return temNumero && temMinuscula && temMaiuscula;
		}
}
