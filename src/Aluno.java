public class Aluno {

    private String nome;
    private int idade;
    private Double n1;
    private Double n2;
    private Double n3;
    private Double n4;

    private Double resp;

    public Aluno(){
    }
    public Aluno(String nome, int idade, Double n1, Double n2, Double n3, Double n4, Double resp) {
        this.nome = nome;
        this.idade = idade;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
        this.n4 = n4;
        this.resp = resp;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public Double getN1() {
        return n1;
    }

    public void setN1(Double n1) {
        this.n1 = n1;
    }

    public Double getN2() {
        return n2;
    }

    public void setN2(Double n2) {
        this.n2 = n2;
    }

    public Double getN3() {
        return n3;
    }

    public void setN3(Double n3) {
        this.n3 = n3;
    }

    public Double getN4() {
        return n4;
    }

    public void setN4(Double n4) {
        this.n4 = n4;
    }

    public Double getResp() {
        return resp;
    }

    public void setResp(Double resp) {
        this.resp = resp;
    }

    public Double calcularNota(){
        return (n1 + n2 + n3 + n4) / 4;

    }

    public Boolean aprovado(){
        return calcularNota() >= 6.0;
    }
}
