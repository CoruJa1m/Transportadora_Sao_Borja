package Class;

import java.sql.Date;

import javax.swing.JOptionPane;

public class Caminhao extends Veiculo  implements Entrega{


    private String nomeCaminhao;
    private String marcaCaminhao;
    private String usoCaminhao;



    
   public Caminhao(String placa, String modelo, String ano, Date dataCompra, Date dataRevisao, String nomeCaminhao,
            String marcaCaminhao, String usoCaminhao) {
        super(placa, modelo, ano, dataCompra, dataRevisao);
        this.nomeCaminhao = nomeCaminhao;
        this.marcaCaminhao = marcaCaminhao;
        this.usoCaminhao = usoCaminhao;
    }


   public Caminhao(String nomeCaminhao, String marcaCaminhao, String usoCaminhao) {
        this.nomeCaminhao = nomeCaminhao;
        this.marcaCaminhao = marcaCaminhao;
        this.usoCaminhao = usoCaminhao;
    }


   public String getNomeCaminhao() {
        return nomeCaminhao;
    }


    public void setNomeCaminhao(String nomeCaminhao) {
        this.nomeCaminhao = nomeCaminhao;
    }


    public String getMarcaCaminhao() {
        return marcaCaminhao;
    }


    public void setMarcaCaminhao(String marcaCaminhao) {
        this.marcaCaminhao = marcaCaminhao;
    }


    public String getUsoCaminhao() {
        return usoCaminhao;
    }


    public void setUsoCaminhao(String usoCaminhao) {
        this.usoCaminhao = usoCaminhao;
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
            "Nome do veículo: " + nomeCaminhao + "\n" +
            "Marca: " + marcaCaminhao + "\n" +
            "Local de entrega: " + local + "\n" +
            "Motorista responsável: " + motorista + "\n" +
            "Responsável pelo veículo: " + responsavel;

    return retorno;
}
   @Override
   public  String mostrarDados(){
    return "------------------------"+ "\n" + "placa" + getPlaca() + "\n" + "modelo: " + getModelo() + "\n" + "ano: " + getAno() + "\n" + "dataCompra: " + getDataCompra() + "\n" + "dataRevisao: " + getDataRevisao() + "\n" + "nomeCaminhao: " + getNomeCaminhao() + "\n" + "marcaCaminhao: " + getMarcaCaminhao() + "\n" + "usoCaminhao: " + getUsoCaminhao() + "------------------------"+ "\n";
   }
}
