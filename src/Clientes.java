public class Clientes {
    private String nome;  //atributos
    private int idade;
    private int senha;

    public Clientes(String Nome, int Idade, int senha){
        this.nome = Nome;           //fazendo o valor ser recebido e salvando o valor no objeto
        this.idade = Idade;
        this.senha = senha; //parametro
    }

    @Override
    public String toString(){  // para sobreescrever os métodos
        return  " Nome: " + nome +
                " | Idade: " + idade +
                " | Número da Senha: " + senha;


    }
}
