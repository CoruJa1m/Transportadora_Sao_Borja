package Class;

import java.sql.Date;

import javax.swing.JOptionPane;

public class Carro extends Veiculo implements Entrega {

    private String nomeCarro;
    private String marcaCarro;
    private String usoCarro;

    public Carro(String placa, String modelo, String ano, Date dataCompra, Date dataRevisao, String nomeCarro,
            String marcaCarro, String usoCarro) {
        super(placa, modelo, ano, dataCompra, dataRevisao);
        this.nomeCarro = nomeCarro;
        this.marcaCarro = marcaCarro;
        this.usoCarro = usoCarro;
    }

    public Carro(String nomeCarro, String marcaCarro, String usoCarro) {
        this.nomeCarro = nomeCarro;
        this.marcaCarro = marcaCarro;
        this.usoCarro = usoCarro;
    }

    public String getNomeCarro() {
        return nomeCarro;
    }

    public void setNomeCarro(String nomeCarro) {
        this.nomeCarro = nomeCarro;
    }

    public String getMarcaCarro() {
        return marcaCarro;
    }

    public void setMarcaCarro(String marcaCarro) {
        this.marcaCarro = marcaCarro;
    }

    public String getUsoCarro() {
        return usoCarro;
    }

    public void setUsoCarro(String usoCarro) {
        this.usoCarro = usoCarro;
    }

    @Override
    public String mostrarDados() {
        return "------------------------"+ "\n" +"placa: " + getPlaca() + "\n" + "modelo: " + getModelo() + "\n" + "ano: " + getAno() + "\n"
                + "dataCompra: " + getDataCompra() + "\n" + "dataRevisao: " + getDataRevisao() + "\n" + "nomeCarro: "
                + getNomeCarro() + "\n" + "marcaCarro: " + getMarcaCarro() + "\n" + "usoCarro: " + getUsoCarro() +"------------------------"+ "\n";
    }

          @Override
public String dadosEntrega() {

    JOptionPane.showMessageDialog(
        null,
        "========== ENTREGA =========="
    );

    String local = JOptionPane.showInputDialog(
        "Informe o local de entrega:"
    );

    String motorista = JOptionPane.showInputDialog(
        "Informe o motorista responsável pela entrega:"
    );

    String responsavel = JOptionPane.showInputDialog(
        "Informe o responsável do veículo:"
    );

    String retorno =
            "========== ENTREGA ==========\n" +
            "Nome do veículo: " + nomeCarro + "\n" +
            "Marca: " + marcaCarro + "\n" +
            "Local de entrega: " + local + "\n" +
            "Motorista responsável: " + motorista + "\n" +
            "Responsável pelo veículo: " + responsavel;

    return retorno;
}

}

        
        
    