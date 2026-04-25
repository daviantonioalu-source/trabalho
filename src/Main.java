import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Fila fila = new Fila(2);

        int op = 0;

        do {  // para executar pelo menos uma vez

            System.out.println("==>Fila<==");   //menu básico
            System.out.println("1 - Adicionar Cliente");
            System.out.println("2 - Atender o Cliente");
            System.out.println("3 - Listar os Clientes da lista");
            System.out.println("4 - Sair");


            op = sc.nextInt();

            switch (op){
                case 1:
                    System.out.println("Nome: ");
                    String Nome = sc.next();

                    System.out.println("Idade: ");
                    int Idade = sc.nextInt();

                    System.out.println("Numero da Senha: ");
                    int senha = sc.nextInt();

                    Clientes c = new Clientes( Nome, Idade, senha);
                    fila.enqueue(c);
                    break;

                case 2:
                    Clientes C = fila.dequeue();
                    if (C != null) {        //evitar retorno null
                        System.out.println("Chamando: " + C);
                    }
                    break;

                case 3:
                    System.out.println("Clientes na Fila: ");
                    fila.display();
                    break;

                case 4:
                    System.out.println("Saindo do Sistema... ");
                    break;

                default:
                    System.out.println("A opção digitata é inválida, por gentileza revise as opções disponíveis");
                    break;

            }

        }while (op != 4);

        sc.close();
    }

}
