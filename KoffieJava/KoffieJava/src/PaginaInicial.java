import java.util.Scanner;

public class PaginaInicial {
	public void mostrar() {
		Scanner sc = new Scanner(System.in);
		
		Inicio inicio = new Inicio();
		
		int escolha;
        do {
        	System.out.println("\n\n\n");
    		System.out.println("===== Bem vindo a página inicial! =====\n");
    		System.out.println("1 - Cardápio");
    		System.out.println("2 - Eventos");
    		System.out.println("3 - Sobre nós");
    		System.out.println("4 - Voltar");
            System.out.print("\nEscolha para onde deseja ir: ");

            
            escolha = sc.nextInt();
        	String login;
        	int pagamento;

            switch (escolha) {
                case 1:
                int escolha1;
                   System.out.println("\n\n===== Nosso Cardápio: =====\n\n1 - Brownies\r\n"
                   		+ "2 - Cookies\r\n"
                   		+ "3 - Bolos\r\n"
                   		+ "4 - Café\r\n"
                   		+ "5 - Croissant Recheado\r\n"
                   		+ "6 - Bebidas\r\n"
                   		+ "7 - Voltar ao Menu Principal\n");
                   	System.out.print("Selecione para onde deseja ir: ");
                   do {

                   escolha1 = sc.nextInt();
                   switch (escolha1) {
                   case 1:
                	   String compra;
                	   
                	   int brownie;
                	   System.out.println("\n\n===== Brownies =====\n");
                	   System.out.println("1 - Brownie de chocolate\nR$: 24,90\n");
                	   System.out.println("2 - Brownie com bombom\nR$: 999,90\n");
                	   System.out.println("3 - Brownie com sorvetinho\nR$: 27,90\n");
                	   System.out.println("4 - Brownie de leite ninho trufado\nR$: 35,90\n");
                	   System.out.println("5 - ");
                	   System.out.println("Deseja comprar algum produto? (S/N)");
                	   compra = sc.next();
                	   if (compra.equalsIgnoreCase("S")) {
                		   System.out.println("Já possui login? (S/N)");
                		   login = sc.next();
                		   if(login.equalsIgnoreCase("N")) {
                			   PaginaLogin.mostrar();
                		   } else {
                			   System.out.println("Selecione o número do brownie que deseja comprar: ");
                    		   brownie = sc.nextInt();
                    		   System.out.println("Você escolheu o brownie: "+brownie);
                    		   System.out.println("Digite a forma de pagamento: ");
                    		   System.out.println("1 - Pix\n2 - Dinheiro\n3 - Cartão de Débito\n4 - Cartão de Crédito\n5 - Vale Refeição");
                    		   pagamento = sc.nextInt();
                    		   if (pagamento == 1 || pagamento == 2 || pagamento == 3 || pagamento == 4 || pagamento == 5) {
                    		   System.out.println("Compra reservada com sucesso!");
                    		   mostrar();
                    		   } else {
                    			   System.out.println("Valor incorreto");
                    		   }
                		   }}  else {
                		   System.out.println("Voltando para o inicio!");
                		   mostrar();
                	   }
                	   break;
                	   
                   case 2:
                	   String compra1;
                	   int cookie;
                	   System.out.println("\n\n===== Cookies =====\n");
                	   System.out.println("1 - Cookie com Amendoin\nR$: 18,00\n");
                	   System.out.println("2 - Cookie de baunilha\nR$: 16,90\n");
                	   System.out.println("3 - Red Velvet\nR$: 18,00\n");
                	   System.out.println("4 - Tradicional\nR$: 16,90\n");
                	   System.out.println("5 - Cookie de Nutella \nR$ 21,00\n");
                	   System.out.println("Deseja comprar algum produto? (S/N)");
                	   compra = sc.next();
                	   if (compra.equalsIgnoreCase("S")) {
                		   System.out.println("Já possui login? (S/N)");
                		   login = sc.next();
                		   if(login.equalsIgnoreCase("N")) {
                			   PaginaLogin.mostrar();
                		   } else {
                			   System.out.println("Selecione o número do brownie que deseja comprar: ");
                		   cookie = sc.nextInt();
                		   System.out.println("Você escolheu o brownie :"+cookie);
                		   System.out.println("Digite a forma de pagamento: ");
                		   System.out.println("1 - Pix\n2 - Dinheiro\n3 - Cartão de Débito\n4 - Cartão de Crédito\n5 - Vale Refeição");
                		   pagamento = sc.nextInt();
                		   if (pagamento == 1 || pagamento == 2 || pagamento == 3 || pagamento == 4 || pagamento == 5) {
                    		   System.out.println("Compra reservada com sucesso!");
                    		   mostrar();
                    		   } else {
                    			   System.out.println("Valor incorreto");
                    		   }
              
                	   }}  else {
                		   System.out.println("Voltando para o inicio!");
                		   mostrar();
                	   }
                	   break;
                	   
                   case 3: 
                	   String compra2;
                	   int bolos;
                	   System.out.println("\n\n===== Bolos =====\n");
                	   System.out.println("1 - Chocolate Tradicional\nR$: 29,90\n");
                	   System.out.println("2 - Ninho com Morango\nR$: 30,00\n");
                	   System.out.println("3 - Nozes\nR$: 35,90\n");
                	   System.out.println("4 - Cacau\nR$: 16,90\n");
                	   System.out.println("5 - Cenoura \nR$ 29,90\n");
                	   System.out.println("6 - Choc Branco e Preto\nR$: 28,00\n");
                	   System.out.println("Deseja comprar algum produto? (S/N)");
                	   compra2 = sc.next();
                	   if (compra2.equalsIgnoreCase("S")) {
                		   System.out.println("Já possui login? (S/N)");
                		   login = sc.next();
                		   if(login.equalsIgnoreCase("N")) {
                			   PaginaLogin.mostrar();
                		   } else {
                			   System.out.println("Já possui login?");
                		   bolos = sc.nextInt();
                		   System.out.println("Você escolheu o brownie :"+bolos);
                		   System.out.println("Digite a forma de pagamento: ");
                		   System.out.println("1 - Pix\n2 - Dinheiro\n3 - Cartão de Débito\n4 - Cartão de Crédito\n5 - Vale Refeição");
                		   pagamento = sc.nextInt();
                		   if (pagamento == 1 || pagamento == 2 || pagamento == 3 || pagamento == 4 || pagamento == 5) {
                    		   System.out.println("Compra reservada com sucesso!");
                    		   mostrar();
                    		   } else {
                    			   System.out.println("Valor incorreto");
                    		   }
                	   }}  else {
                		   System.out.println("Voltando para o inicio!");
                		   mostrar();
                	   }
                	   break;
                	   
                   case 4:
                	   String compra3;
                	   int cafe;
                	   System.out.println("\n\n===== Cafés =====\n");
                	   System.out.println("1 - Latte Gelado\nR$: 29,90\n");
                	   System.out.println("2 - Doce de Leite\nR$: 30,00\n");
                	   System.out.println("3 - Caramelo\nR$: 35,90\n");
                	   System.out.println("4 - Chantily e Chocolate\nR$: 26,90\n");
                	   System.out.println("5 - Nutella \nR$ 29,90\n");
                	   System.out.println("6 - Tradicional\nR$: 18,00");
                	   System.out.println("Deseja comprar algum produto? (S/N)");
                	   compra3 = sc.next();
                	   if (compra3.equalsIgnoreCase("S")) {
                		   System.out.println("Já possui login? (S/N)");
                		   login = sc.next();
                		   if(login.equalsIgnoreCase("N")) {
                			   PaginaLogin.mostrar();
                		   } else {System.out.println("Selecione o número do brownie que deseja comprar: ");
                		   cafe= sc.nextInt();
                		   System.out.println("Você escolheu o brownie :"+cafe);
                		   System.out.println("Digite a forma de pagamento: ");
                		   System.out.println("1 - Pix\n2 - Dinheiro\n3 - Cartão de Débito\n4 - Cartão de Crédito\n5 - Vale Refeição");
                		   pagamento = sc.nextInt();
                		   if (pagamento == 1 || pagamento == 2 || pagamento == 3 || pagamento == 4 || pagamento == 5) {
                    		   System.out.println("Compra reservada com sucesso!");
                    		   mostrar();
                    		   } else {
                    			   System.out.println("Valor incorreto");
                    		   }
                	   }}  else {
                		   System.out.println("Voltando para o inicio!");
                		   mostrar();
                	   }
                   break;
                   
                   case 5:
                	   String compra4;
                	   int croassaint;
                	   System.out.println("\n\n===== Croissants  =====\n");
                	   System.out.println("1 - Presunto e queijo\nR$: 29,90\n");
                	   System.out.println("2 - Peito de Peru\nR$: 30,00\n");
                	   System.out.println("3 - Molho Pesto\nR$: 35,90\n");
                	   System.out.println("4 - Frango Grelhado\nR$: 26,90\n");
                	   System.out.println("5 - Salame \nR$ 29,90\n");
                	   System.out.println("Deseja comprar algum produto? (S/N)");
                	   compra4 = sc.next();
                	   if (compra4.equalsIgnoreCase("S")) {
                		   System.out.println("Já possui login? (S/N)");
                		   login = sc.next();
                		   if(login.equalsIgnoreCase("N")) {
                			   PaginaLogin.mostrar();
                		   } else {
                			   System.out.println("Selecione o número do brownie que deseja comprar: ");
                		   croassaint = sc.nextInt();
                		   System.out.println("Você escolheu o brownie :"+croassaint);
                		   System.out.println("Digite a forma de pagamento: ");
                		   System.out.println("1 - Pix\n2 - Dinheiro\n3 - Cartão de Débito\n4 - Cartão de Crédito\n5 - Vale Refeição");
                		   pagamento = sc.nextInt();
                		   if (pagamento == 1 || pagamento == 2 || pagamento == 3 || pagamento == 4 || pagamento == 5) {
                    		   System.out.println("Compra reservada com sucesso!");
                    		   mostrar();
                    		   } else {
                    			   System.out.println("Valor incorreto");
                    		   }
                	   }}  else {
                		   System.out.println("Voltando para o inicio!");
                		   mostrar();
                	   }
                	   break;
                   case 6:
                	   String compra5;
                	   int suco;
                	   System.out.println("\n\n===== Bebidas =====\n");
                	   System.out.println("1 - Melancia\nR$: 29,90\n");
                	   System.out.println("2 - Abacaxi\nR$: 30,00\n");
                	   System.out.println("3 - Pitaia\nR$: 35,90\n");
                	   System.out.println("4 - Uva\nR$: 26,90\n");
                	   System.out.println("5 - Laranja \nR$ 29,90\n");
                	   System.out.println("6 - Morango\nR$: 18,00");
                	   System.out.println("Deseja comprar algum produto? (S/N)");
                	   compra5 = sc.next();
                	   if (compra5.equalsIgnoreCase("S")) {
                		   System.out.println("Já possui login? (S/N)");
                		   login = sc.next();
                		   if(login.equalsIgnoreCase("N")) {
                			   PaginaLogin.mostrar();
                		   } else { 
                			   System.out.println("Selecione o número do brownie que deseja comprar: ");
                		   suco = sc.nextInt();
                		   System.out.println("Você escolheu o brownie :"+suco);
                		   System.out.println("Digite a forma de pagamento: ");
                		   System.out.println("1 - Pix\n2 - Dinheiro\n3 - Cartão de Débito\n4 - Cartão de Crédito\n5 - Vale Refeição");
                		   pagamento = sc.nextInt();
                		   if (pagamento == 1 || pagamento == 2 || pagamento == 3 || pagamento == 4 || pagamento == 5) {
                    		   System.out.println("Compra reservada com sucesso!");
                    		   mostrar();
                    		   } else {
                    			   System.out.println("Valor incorreto");
                    		   }
                	   }}  else {
                		   System.out.println("Voltando para o inicio!");
                		   mostrar();
                	   }
                	   break;
                	   
                   case 7:
                	   inicio.mostrar();
                	   break;
                   
                   }
                   } while (escolha1 != 0);
       
                   
                case 2:
                	PaginaEventos.mostrar();
                	break;
                	
                case 3:
                	PaginaSobreNos.mostrar();
                	break;
                case 4:
                	inicio.mostrar();
                	break;
            
                default:
                    System.out.println("Opção inválida.");
            }
        } while (escolha != 0);
	}
}
