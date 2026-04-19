public class CarroBuilder extends VeiculoBuilder {
    @Override
    public void buildTipo() { veiculo.setTipo("Carro de Passeio"); }
    
    @Override
    public void buildMotor() { veiculo.setMotor("1.0 Flex - 3 Cilindros"); }
    
    @Override
    public void buildTransmissao() { veiculo.setTransmissao("Manual de 5 marchas"); }
    
    @Override
    public void buildCor() { veiculo.setCor("Branco Perolizado"); }
    
    @Override
    public void buildRodas() { veiculo.setRodas("4 Rodas de Liga Leve Aro 15"); }
}