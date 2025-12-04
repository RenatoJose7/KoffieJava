import java.util.Scanner;

public class PaginaLogin {
	
	public static void mostrar() {
		
		Scanner sc = new Scanner(System.in);
		String emailRegistro ;
		String email;
		String nomeCompleto;
		int senha;
		int senhaRegistro;
		
		System.out.println("===== Login =====\n");
		System.out.println("Já possui conta?");
		System.out.println("1 - Sim\n2 - Não\n3 - Voltar");
		int conta = sc.nextInt();
		if(conta == 2) {
			System.out.println("Vamos realizar seu cadastro!");
			System.out.println("Informe seu nome: ");
			nomeCompleto = sc.next();
			System.out.println("Informe seu email: ");
			emailRegistro = sc.next();
			System.out.println("Informe sua senha: \n(Contendo 6 números).");
			senha = sc.nextInt();
			do {
			System.out.println("Confirme a senha:");
			senhaRegistro = sc.nextInt();
				if(senha != senhaRegistro) {
					System.out.println("Senha Incorreta tente novamente");
				} 
			} while(senha != senhaRegistro);
			System.out.println("Cadastro realizado com Sucesso, Bem vindo "+nomeCompleto+"!\nVoltando para a tela inicial.");
			Inicio.mostrar();
		} else if(conta == 1) {
			System.out.println("Informe seu email:");
			emailRegistro = sc.next();
			System.out.println("Informe sua senha");
			senha = sc.nextInt();
		} else if(conta == 3){
			Inicio.mostrar();
		} else {
			System.out.println("Opção inválida");
		}
		
	
}}
