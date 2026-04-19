public abstract class VeiculoBuilder {
    protected Veiculo veiculo;

    public void criarNovoVeiculo() {
        veiculo = new Veiculo();
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public abstract void buildTipo();
    public abstract void buildMotor();
    public abstract void buildTransmissao();
    public abstract void buildCor();
    public abstract void buildRodas();
}