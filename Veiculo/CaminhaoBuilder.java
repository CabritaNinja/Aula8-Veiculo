public class CaminhaoBuilder extends VeiculoBuilder {
    @Override
    public void buildTipo() { veiculo.setTipo("Caminhão de Carga"); }
    
    @Override
    public void buildMotor() { veiculo.setMotor("V8 Turbo Diesel 500cv"); }
    
    @Override
    public void buildTransmissao() { veiculo.setTransmissao("Automática Pesada 12 marchas"); }
    
    @Override
    public void buildCor() { veiculo.setCor("Vermelho Sólido"); }
    
    @Override
    public void buildRodas() { veiculo.setRodas("6 Rodas de Aço Aro 22.5"); }
}