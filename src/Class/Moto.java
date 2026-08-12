
package Class;

import java.sql.Date;

import javax.swing.JOptionPane;

public class Moto extends Veiculo implements Entrega{

    private String nomeMoto;
    private String marcaMoto;
    private String usoMoto;

    




    public Moto(String placa, String modelo, String ano, Date dataCompra, Date dataRevisao, String nomeMoto,
            String marcaMoto, String usoMoto) {
        super(placa, modelo, ano, dataCompra, dataRevisao);
        this.nomeMoto = nomeMoto;
        this.marcaMoto = marcaMoto;
        this.usoMoto = usoMoto;
    }




    public Moto(String nomeMoto, String marcaMoto, String usoMoto) {
        this.nomeMoto = nomeMoto;
        this.marcaMoto = marcaMoto;
        this.usoMoto = usoMoto;
    }




    public String getNomeMoto() {
        return nomeMoto;
    }




    public void setNomeMoto(String nomeMoto) {
        this.nomeMoto = nomeMoto;
    }




    public String getMarcaMoto() {
        return marcaMoto;
    }




    public void setMarcaMoto(String marcaMoto) {
        this.marcaMoto = marcaMoto;
    }




    public String getUsoMoto() {
        return usoMoto;
    }




    public void setUsoMoto(String usoMoto) {
        this.usoMoto = usoMoto;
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
            "Nome do veículo: " + nomeMoto + "\n" +
            "Marca: " + marcaMoto + "\n" +
            "Local de entrega: " + local + "\n" +
            "Motorista responsável: " + motorista + "\n" +
            "Responsável pelo veículo: " + responsavel;

    return retorno;
}

    @Override
   public  String mostrarDados(){
    return "------------------------"+ "\n" + "placa: " + getPlaca() + "\n" + "modelo: " + getModelo() + "\n" + "ano: " + getAno() + "\n" + "dataCompra: " + getDataCompra() + "\n" + "dataRevisao: " + getDataRevisao() + "\n" + "nomeMoto: " + getNomeMoto() + "\n" + "marcaMoto: " + getMarcaMoto() + "\n" + "usoMoto: " + getUsoMoto() + "------------------------"+ "\n";
   }
}
