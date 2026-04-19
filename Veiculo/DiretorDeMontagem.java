public class DiretorDeMontagem {
    private VeiculoBuilder builder;

    public void setBuilder(VeiculoBuilder builder) {
        this.builder = builder;
    }
    public void construirVeiculo() {
        builder.criarNovoVeiculo();
        builder.buildTipo();
        builder.buildMotor();       // 1. Motor
        builder.buildTransmissao(); // 2. Transmissão
        builder.buildCor();         // 3. Pintura (Cor)
        builder.buildRodas();       // 4. Rodas
    }

    public Veiculo getVeiculo() {
        return builder.getVeiculo();
    }
}