import java.util.Scanner;

public class MenuABB {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ABBint abb =new ABBint();
        int opcao;
        do{
            System.out.println("0 - Sair");
            System.out.println("1 - Inserir 1 valor no ABB");
            System.out.println("2 - Apresenta a ABB (em ordem)");
            System.out.println("Opcao: ");
            opcao = in.nextInt();
        switch (opcao){
            case 0:
                System.out.println("fechando a execução");
                break;
            case 1:
                System.out.println("Valor a ser inserido: ");
                int valor = in.nextInt();
                abb.root = abb.inserir(abb.root, valor);
                break;
            case 2:
                System.out.println("\t Apresentando a ABB");
                abb.show(abb.root);
                System.out.println();
                break;
            default:
                System.out.println("Opção invaliada");
        }
        }while (opcao != 0);
    }
}
