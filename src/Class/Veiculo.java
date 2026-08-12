package Class;

import java.sql.Date;

public abstract class Veiculo {

    private String placa;
    private String modelo;
    private String ano;
    private Date dataCompra;
    private Date dataRevisao;

    public Veiculo() {
    }

    public Veiculo(String placa, String modelo, String ano, Date dataCompra, Date dataRevisao) {
        this.placa = placa;
        this.modelo = modelo;
        this.ano = ano;
        this.dataCompra = dataCompra;
        this.dataRevisao = dataRevisao;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getAno() {
        return ano;
    }

    public void setAno(String ano) {
        this.ano = ano;
    }

    public Date getDataCompra() {
        return dataCompra;
    }

    public void setDataCompra(Date dataCompra) {
        this.dataCompra = dataCompra;
    }

    public Date getDataRevisao() {
        return dataRevisao;
    }

    public void setDataRevisao(Date dataRevisao) {
        this.dataRevisao = dataRevisao;
    }

    public abstract String mostrarDados();

}
