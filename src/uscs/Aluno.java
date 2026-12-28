package uscs;
public class Aluno extends Pessoa {
    //Atributos
    
    private int matricula;
    
    public void imprimeAluno(){
        super.imprimePessoa();
        System.out.println("Matricula: " + matricula);
    }
    
    public Aluno(){} //Default
    public Aluno(String nome, int idade, int matricula){
        super(nome, idade); // chama o construtor Pessoa
        this.matricula = matricula;
    }
}
