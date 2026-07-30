// Criar uma lista generica de carros
// Criar classes dee carros, diferentes carros
// A lista deve receber cadaa tipo de carro denttro dela
public abstract class Carro {

  protected int potenciaCarro;
  protected int anoCarro;
  protected String modeloCarro;

  public Carro (int potenciaCarro, int anoCarro, String modeloCarro) {
    this.potenciaCarro = potenciaCarro;
    this.anoCarro = anoCarro;
    this.modeloCarro = modeloCarro;
  }


  public abstract void acelerar();
  public abstract void exibirInfo();
}
