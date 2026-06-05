import java.util.Scanner;

public class Binary {
    public static void main(String[] args ) {   

        Scanner sc = new Scanner(System.in);

        int escolha = 0;
            
        while (escolha != 7){
    
        System.out.println("-------------------------------------------");
        System.out.println("CONVERSOR DE SISTEMA DECIMAL/BINÁRIO");
        System.out.println("");
        System.out.println("DIGITE O NÚMERO PARA ESCOLHER UMA OPÇÃO:");
        System.out.println("1 = Transformar de Sistema Decimal para Sistema Binário");
        System.out.println("2 = Transformar de Sistema Binário para Sistema Decimal");
        System.out.println("3 = Transformar de Sistema Hexadecimal para Sistema Decimal");
        System.out.println("4 = Transformar de Sistema Decimal para Sistema Hexadecimal");
        System.out.println("5 = Transformar de Sistema Hexadecimal para Sistema Binário");
        System.out.println("6 = Transformar de Sistema Binário para Sistema Hexadecimal");
        System.out.println("7 = Fechar programa");
        System.out.println("-------------------------------------------");

        if (sc.hasNextInt()){

        escolha = sc.nextInt();

        if(escolha == 1){{
        boolean veritico = false;

        while (!veritico) {
            
            System.out.println("----------------------------------------------");
            System.out.println("Digite o número do SISTEMA DECIMAL desejado!");
            System.out.println("----------------------------------------------");

            if(sc.hasNextInt()){

            veritico = true;

            int decimau = sc.nextInt();
            int original = decimau;
            String binariu = "";

            while (decimau > 0) {
                
                binariu = (decimau % 2) + binariu;
                decimau = decimau / 2;
            }
         
            System.out.println("----------------------------------------------");
            System.out.println("O número "+ original +" em Binário é: "+ binariu);
            System.out.println("----------------------------------------------");

        }else {
            System.out.println("--------------------------------------------------");
            System.out.println("O SISTEMA FALHOU POIS VOCÊ DIGITOU UM CARACTERE.");
            System.out.println("DICA: Digite apenas Números!");
            System.out.println("(RETORNANDO..)");

            sc.next();
             }
           }
        }
        }else if (escolha == 2){{
            boolean valido = false;

            while (!valido) {
                
            System.out.println("-----------------------------------");
            System.out.println("Digite o número BINÁRIO desejado!");
            System.out.println("-----------------------------------");

            if (sc.hasNextInt()){
                
            String numeroBD = sc.next();

            if (numeroBD.matches("[01]+")) {
                
            valido = true;

            int NDR = Integer.parseInt(numeroBD, 2);

            System.out.println("----------------------------------------");
            System.out.println("O número " + numeroBD +" em Decimal é: " + NDR);
            System.out.println("----------------------------------------");

            }else {
                System.out.println("--------------------------------------------");
                System.out.println("DIGITE APENAS NÚMEROS BINÁRIOS (0 e 1)!");
                System.out.println("(RETORNANDO...)");
            }
         }else { // if (sc.hasNextInt()){
            System.out.println("--------------------------------------------------");
            System.out.println("O SISTEMA FALHOU POIS VOCÊ DIGITOU UM CARACTERE.");
            System.out.println("DICA: Digite apenas Números!");
            System.out.println("(RETORNANDO...)");

            sc.next();
         }
         }
        }
        }else if (escolha == 7){{
            System.out.println("-----------------------------------");
            System.out.println("Obrigado por utilizar o programa!");
            System.out.println("-----------------------------------");
        }
        }else {
            System.out.println("-----------------------------");
            System.out.println("OPÇÃO INVALIDA!");
            System.out.println("DICA: Digite APENAS os números que");
            System.out.println("correspondam as opções disponiveis!");
        }
        
    }else {
        System.out.println("--------------------------------------------------");
            System.out.println("FALHA! VOCÊ DIGITOU UM CARACTERE NÃO PERMITIDO!");
            System.out.println("DICA: Digite apenas NÚMEROS INTEIROS");
            
            sc.next();
    }
    
    }
    }
    }

