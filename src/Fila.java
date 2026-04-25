public class Fila {
    private Clientes[] fila;    //vetor objetos
    private int inicio;  //começo fila
    private int fim;    //fim da fila
    private int quantidade;
    private int tamanho;


    public Fila(int tamanho){   //construtor
        fila = new Clientes[tamanho];  //alocado
        inicio = 0;  //indice
        fim = -1;
        quantidade = 0;
        this.tamanho = tamanho;  // tamanho maximo
    }

    public void enqueue(Clientes c){         //add cli
        if (quantidade == tamanho){
            System.out.println("Fila Cheia Chefe 👌");
                return;
        }
        fim++;
        quantidade++;
        fila [fim] = c; //coloca o cliente
    }

    public Clientes dequeue(){ //remover
        if (quantidade == 0){
            System.out.println("Fila Vazia Chefe"); // verificando
            return null;
        }
            Clientes c  = fila[inicio];
            for (int i = 0; i < fim; i++){  // percorrendo
            fila[i] = fila[i+1];
        }
            fim--;
            quantidade--;   //atualiza
            return c;
    }

    public void display(){
        if (quantidade == 0){
            System.out.println("Fila vazia "); //verificação
            return;
        }

        for (int i = 0; i <= fim; i++){ //percorre a fila para lista-la
            System.out.println(fila[i]);
        }
    }






}
