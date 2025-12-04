import java.util.Scanner;

public class Inicio {
    public static void main(String[] args) {
    	mostrar();
        }
    
    
        public static void mostrar() {
        Scanner sc = new Scanner(System.in);
        PaginaSobreNos sobre = new PaginaSobreNos();
        PaginaLogin login = new PaginaLogin();
        PaginaInicial inicio = new PaginaInicial();

        int escolha;
        do {
        	System.out.println("\n\nBem Vindo a Koffie!");
            System.out.println("\n====== MENU =======");
            System.out.println();
            System.out.println("1 - Início");
            System.out.println("2 - Sobre nós");
            System.out.println("3 - Login");
            System.out.println("4 - Sair\n");
            System.out.print("Selecione o número para onde deseja ir: ");

            
            escolha = sc.nextInt();
        	

            switch (escolha) {
                case 1:
                   inicio.mostrar();
                case 2:
                	sobre.mostrar();
                    break;
                case 3:
                	PaginaLogin.mostrar();
                	break;
                case 4:
                	System.out.println("Obrigado por nos visitar!");
                	break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (escolha != 0);

        }
    }

