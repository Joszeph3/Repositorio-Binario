import java.util.Scanner;

public class Binary {
    public static void main(String[] args ) {   

        Scanner sc = new Scanner(System.in);

        int escolha = 0;
            
        while (escolha != 1 && escolha != 2){
            while (escolha != 3) {
                
            
        System.out.println("-------------------------------------------");
        System.out.println("DIGITE O NÚMERO PARA ESCOLHER UMA OPÇÃO:");
        System.out.println("1 = Transformar de Decimal para binário");
        System.out.println("2 = Transformar de Binário para decimal");
        System.out.println("3 = Fechar programa");
        System.out.println("-------------------------------------------");

        if (sc.hasNextInt()){

        escolha = sc.nextInt();

        if(escolha == 1){{
            System.out.println("-----------------------------------");
            System.out.println("Digite o número DECIMAL desejado!");
            System.out.println("-----------------------------------");

            int decimau = sc.nextInt();
            String binariu = "";

            while (decimau > 0) {
                
                binariu = (decimau % 2) + binariu;
                decimau = decimau / 2;
            }
         
            System.out.println("----------------------------------------");
            System.out.println("O número "+ decimau +" em Binário é: "+ binariu);
            System.out.println("----------------------------------------");
        }
        }else if (escolha == 2){{
            System.out.println("-----------------------------------");
            System.out.println("Digite o número BINÁRIO desejado!");
            System.out.println("-----------------------------------");

            String numeroBD = sc.next();

            int NDR = Integer.parseInt(numeroBD, 2);

            System.out.println("----------------------------------------");
            System.out.println("O número " + numeroBD +" em Decimal é: " + NDR);
            System.out.println("----------------------------------------");

        }
        }else if (escolha == 3){{
            System.out.println("-----------------------------------");
            System.out.println("Obrigado por utilizar o programa!");
            System.out.println("-----------------------------------");
        }
        }else {
            System.out.println("-----------------------------");
            System.out.println("OPÇÃO INVALIDA!");
            System.out.println("ecolha novamente.");
        }
        
    }else {
        System.out.println("-----------------------------");
            System.out.println("DIGITE APENAS NÚMEROS!");
            System.out.println("ecolha novamente.");

            sc.next();
    }
    
    }
    }
    }
}
