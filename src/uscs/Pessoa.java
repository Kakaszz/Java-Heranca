package uscs;
public class Pessoa {
    //Atributos
    private String nome;
    private int idade;
    
    //Métodos
    
    public void imprimePessoa(){
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }
    public Pessoa (){} //Default
    public Pessoa(String nome, int idade){
        this.nome = nome;
        this.idade = idade;
    }
}
