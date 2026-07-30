import java.util.List;
import java.util.ArrayList;

public class Programa {
  public static void main(String[] args) {
    List<Carro>  listaCarros = new ArrayList<>();

    Carro carroHyundaiInstancia = new CarroHyundai(800, 2020, "HB20");
    Carro carroHondaInstancia = new CarroHonda(1200, 2021, "Civic");

    listaCarros.add(carroHondaInstancia);
    listaCarros.add(carroHyundaiInstancia);

    for(Carro c: listaCarros){
      c.acelerar();
      c.exibirInfo();
    }
  }
}
