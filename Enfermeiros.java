public class Enfermeiros extends Funcionarios {
    private int COREM;
    public Enfermeiros(long cpf, String nome, int cod, int COREM) {
        super(cpf, nome, cod);
        setCOREM(COREM);
    }
    //getter
    public int getCOREM(){
        return COREM;
    }

    //setter
    public void setCOREM(int COREM){
        this.COREM=COREM;
    }

    //método
    @Override
    Object ficha(){
        Object salvaFicha = new Object[]{"Enfermeiro", getCodFuncionario(), getNome(), getCpf(), getCOREM()};
        return salvaFicha;
    }
}