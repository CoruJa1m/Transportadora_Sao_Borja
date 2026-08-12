import Class.Caminhao;
import Class.Carro;
import Class.Drone;
import Class.Moto;

public class App {
    public static void main(String[] args) throws Exception {
     

        Caminhao caminhao1 = new Caminhao("123456", "2024", "2025", null, null, "scania5454", "scania", "entrega");
        Carro carro1 = new Carro("34555", "2021", "2020", null, null, "gol", "volksvagem", "entrega");
        Drone drone1 = new Drone("15654545", "jdjefw", "entrega/segurança");
        Moto moto1 = new Moto("545445", "2026", "2026", null, null, "hornete", "honda", "entrega") ;

        System.out.println(caminhao1.mostrarDados());
        System.out.println(carro1.mostrarDados());
        System.out.println(drone1.mostrarDados());
        System.out.println(moto1.mostrarDados());

    System.out.println(moto1.dadosEntrega());
    System.out.println(carro1.dadosEntrega());
    System.out.println(drone1.dadosEntrega());

        
    }
}
