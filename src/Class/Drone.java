package Class;

import javax.swing.JOptionPane;

public class Drone implements Entrega {

    private String numeroIdentificacao;
    private String marcaDrone;
    private String usoDrone;

    public Drone() {
    }




    public Drone(String numeroIdentificacao, String marcaDrone, String usoDrone) {
        this.numeroIdentificacao = numeroIdentificacao;
        this.marcaDrone = marcaDrone;
        this.usoDrone = usoDrone;
    }

    public String getNumeroIdentificacao() {
        return numeroIdentificacao;
    }

    public void setNumeroIdentificacao(String numeroIdentificacao) {
        this.numeroIdentificacao = numeroIdentificacao;
    }

    public String getMarcaDrone() {
        return marcaDrone;
    }

    public void setMarcaDrone(String marcaDrone) {
        this.marcaDrone = marcaDrone;
    }

    public String getUsoDrone() {
        return usoDrone;
    }

    public void setUsoDrone(String usoDrone) {
        this.usoDrone = usoDrone;
    }


    public String mostrarDados() {
        return "------------------------"+ "\n" + "numeroIdentificacao: " + getNumeroIdentificacao() + "\n" + "marcaDrone: " + getMarcaDrone() + "\n"
                + "usoDrone: " + getUsoDrone() + "------------------------"+ "\n";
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
            "Nome do veículo: " + numeroIdentificacao + "\n" +
            "Marca: " + marcaDrone + "\n" +
            "Local de entrega: " + local + "\n" +
            "Motorista responsável: " + motorista + "\n" +
            "Responsável pelo veículo: " + responsavel;

    return retorno;
}
}
