public class Ninja {

    String nome;
    int idade;
    String missao;
    String nivelDificuldade;
    String statusDaMissao;
    String habilidadeEspecial;

    public void mostrarInformacoes() {
        System.out.println("O nome do Ninja é: " + nome);
        System.out.println("O Ninja tem: " + idade + " Anos");
        System.out.println("Missão atual: " + missao);
        System.out.println("Dificuldade da Missão: " + nivelDificuldade);
        System.out.println("Status da Missão: " + statusDaMissao);
    }

    public void nome() {
        System.out.println(nome);
    }


}
