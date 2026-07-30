public class CarroHyundai extends Carro  {
  public CarroHyundai(int potenciaCarro, int anoCarro, String modeloCarro){
    super(potenciaCarro, anoCarro, modeloCarro);
  }

  @Override
  public void acelerar(){
    System.out.println("Acelerando o " + modeloCarro);
  }

  @Override
  public void exibirInfo(){
    System.out.println("Carro da Hyundai");
    System.out.println("Ano: " + anoCarro);
    System.out.println("Modelo: " + modeloCarro);
    System.out.println("Potencia: " + potenciaCarro);
    System.out.println("################");
  }
}
