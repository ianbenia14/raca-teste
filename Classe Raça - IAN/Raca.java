public class Raca {
    private final int idRaca;       
    private String nome;
    private String especie;
    private String paisDeOrigem;
    private boolean riscoDeExtincao; 

    public Raca(int idRaca, String nome, String especie, String paisDeOrigem) {
        this.idRaca = idRaca;
        this.nome = nome;
        this.especie = especie;
        this.paisDeOrigem = paisDeOrigem;
        this.riscoDeExtincao = false;
    }

    public boolean analisarExtincao(boolean perdaPopularidade, boolean faltaConservacao,
                                    boolean aumentoMudancas, boolean aumentoDoenca) {
        int calcularExtincao = 0;

        if (perdaPopularidade) {
            calcularExtincao += 1;
        }
        if (faltaConservacao) {
            calcularExtincao += 1;
        }
        if (aumentoMudancas) {
            calcularExtincao += 2;
        }
        if (aumentoDoenca) {
            calcularExtincao += 2;
        }

        riscoDeExtincao = (calcularExtincao >= 5);
        return riscoDeExtincao;
    }

    public int getIdRaca() {
        return idRaca;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecie() {
        return especie;
    }

    public String getPaisDeOrigem() {
        return paisDeOrigem;
    }

    public boolean isRiscoDeExtincao() {
        return riscoDeExtincao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public void setPaisDeOrigem(String paisDeOrigem) {
        this.paisDeOrigem = paisDeOrigem;
    }
}
