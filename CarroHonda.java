public class CarroHonda extends Carro{

  public CarroHonda(int potenciaCarro, int anoCarro, String modeloCarro) {
    super(potenciaCarro, anoCarro, modeloCarro);
  }

  @Override
  public void acelerar() {
    System.out.println("Acelerandoo o " + modeloCarro);
  }

  @Override
  public void exibirInfo(){
    System.out.println("Carro da Honda");
    System.out.println("Ano: " + anoCarro);
    System.out.println("Modelo: " + modeloCarro);
    System.out.println("Potencia: " + potenciaCarro);
    System.out.println("################");
  }
}
