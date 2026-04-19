public class Veiculo {
    private String tipo;
    private String motor;
    private String transmissao;
    private String cor;
    private String rodas;

    public void setTipo(String tipo) { this.tipo = tipo; }
    public void setMotor(String motor) { this.motor = motor; }
    public void setTransmissao(String transmissao) { this.transmissao = transmissao; }
    public void setCor(String cor) { this.cor = cor; }
    public void setRodas(String rodas) { this.rodas = rodas; }

    @Override
    public String toString() {
        return "Veículo Finalizado: [" + tipo + "]\n" +
               " - Motor: " + motor + "\n" +
               " - Transmissão: " + transmissao + "\n" +
               " - Pintura (Cor): " + cor + "\n" +
               " - Rodas: " + rodas + "\n";
    }
}