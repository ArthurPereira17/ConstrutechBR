public class Profissional{
    private int id;
    private String nome;
    private String cpf;
    private static int contador = 1;

    public Profissional(String nome, String cpf){
        setId();
        setNome(nome);
        setCpf(cpf);
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
    public String getCpf() {
        return cpf;
    }

    public int getId() {
        return id;
    }
    public void setId() {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
}
