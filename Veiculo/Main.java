public class Main {
    public static void main(String[] args) {
        DiretorDeMontagem diretor = new DiretorDeMontagem();

        System.out.println("--- INICIANDO PRODUÇÃO NA FÁBRICA ---\n");

        VeiculoBuilder construtorCarro = new CarroBuilder();
        diretor.setBuilder(construtorCarro);
        diretor.construirVeiculo();
        Veiculo carro = diretor.getVeiculo();
        System.out.println(carro);

        VeiculoBuilder construtorCaminhao = new CaminhaoBuilder();
        diretor.setBuilder(construtorCaminhao);
        diretor.construirVeiculo();
        Veiculo caminhao = diretor.getVeiculo();
        System.out.println(caminhao);

        VeiculoBuilder construtorMoto = new MotoBuilder();
        diretor.setBuilder(construtorMoto);
        diretor.construirVeiculo();
        Veiculo moto = diretor.getVeiculo();
        System.out.println(moto);
    }
}