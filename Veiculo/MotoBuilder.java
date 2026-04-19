public class MotoBuilder extends VeiculoBuilder {
    @Override
    public void buildTipo() { veiculo.setTipo("Motocicleta Esportiva"); }
    
    @Override
    public void buildMotor() { veiculo.setMotor("600cc - 4 Cilindros em Linha"); }
    
    @Override
    public void buildTransmissao() { veiculo.setTransmissao("Manual Sequencial de 6 marchas"); }
    
    @Override
    public void buildCor() { veiculo.setCor("Preto Metálico"); }
    
    @Override
    public void buildRodas() { veiculo.setRodas("2 Rodas de Alumínio Forjado Aro 17"); }
}