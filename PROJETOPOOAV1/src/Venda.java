public class Venda {
    public Veiculo veiculo;
    public Cliente cliente;
    public String dataVenda;
    public double valorVenda;
    public String formaPagamento;

    public Venda(Veiculo veiculo, Cliente cliente, String dataVenda, double valorVenda, String formaPagamento) {
        this.veiculo = veiculo;
        this.cliente = cliente;
        this.dataVenda = dataVenda;
        this.valorVenda = valorVenda;
        this.formaPagamento = formaPagamento;
    }

    public String toString() {
        return String.format("<Venda: veiculo= %s (%s), cliente= %s, dataVenda=%s, valorVenda=%.2f, formaPagamento=%s>",
                veiculo.modelo, veiculo.placa, cliente.nome, dataVenda, valorVenda, formaPagamento);
    }
}
