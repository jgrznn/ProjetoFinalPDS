package model;

public class Animal {

    private String brinco;
    private String nome;
    private String raca;
    private String sexo;
    private double peso;
    private String nascimento;
    private String lote;
    private boolean vacinado;

    public Animal(String brinco, String nome, String raca, String sexo, double peso,
            String nascimento, String lote, boolean vacinado) {
        this.brinco = brinco;
        this.nome = nome;
        this.raca = raca;
        this.sexo = sexo;
        this.peso = peso;
        this.nascimento = nascimento;
        this.lote = lote;
        this.vacinado = vacinado;
    }

    public String getBrinco() {
        return brinco;
    }

    public void setBrinco(String brinco) {
        this.brinco = brinco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getNascimento() {
        return nascimento;
    }

    public void setNascimento(String nascimento) {
        this.nascimento = nascimento;
    }

    public String getLote() {
        return lote;
    }

    public void setLote(String lote) {
        this.lote = lote;
    }

    public boolean isVacinado() {
        return vacinado;
    }

    public void setVacinado(boolean vacinado) {
        this.vacinado = vacinado;
    }
}
