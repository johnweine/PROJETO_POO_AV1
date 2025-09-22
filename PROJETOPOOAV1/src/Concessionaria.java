import java.util.ArrayList;

public class Concessionaria {
    public String nome;
    public ArrayList<Veiculo> veiculos;
    public ArrayList<Cliente> clientes;
    public ArrayList<Venda> vendas;
    public int totalVeiculos;
    public int totalClientes;
    public int totalVendas;

    public Concessionaria(String nome) {
        this.nome = nome;
        this.veiculos = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.vendas = new ArrayList<>();
        this.totalVeiculos = 0;
        this.totalClientes = 0;
        this.totalVendas = 0;
    }

    public boolean adicionarVeiculo(Veiculo veiculo) {
        for (int i = 0; i < this.totalVeiculos; i++) {
            if (this.veiculos.get(i).placa.equals(veiculo.placa)) {
                return false;
            }
        }
        veiculos.add(veiculo);
        totalVeiculos++;
        return true;
    }

    public boolean removerVeiculo(String placa) {
        for (int i = 0; i < this.totalVeiculos; i++) {
            Veiculo veiculo = veiculos.get(i);
            if (veiculo.placa.equalsIgnoreCase(placa)) {
                veiculos.remove(i);
                totalVeiculos--;
                return true;
            }
        }
        return false;
    }

    public ArrayList<Veiculo> buscarVeiculoPorMarca(String marca) {
        ArrayList<Veiculo> veiculosEncontrados = new ArrayList<>();
        for (int i = 0; i < this.totalVeiculos; i++) {
            Veiculo veiculo = veiculos.get(i);
            if (veiculo.marca.equalsIgnoreCase(marca)) {
                veiculosEncontrados.add(veiculo);
            }
        }
        return veiculosEncontrados;
    }

    public ArrayList<Veiculo> buscarVeiculoPorModelo(String modelo) {
        ArrayList<Veiculo> veiculosEncontrados = new ArrayList<>();
        for (int i = 0; i < this.totalVeiculos; i++) {
            Veiculo veiculo = veiculos.get(i);
            if (veiculo.modelo.equalsIgnoreCase(modelo)) {
                veiculosEncontrados.add(veiculo);
            }
        }
        return veiculosEncontrados;
    }

    public boolean cadastrarCliente(Cliente cliente) {
        for (int i = 0 ; i < this.totalClientes; i++){
            if (this.clientes.get(i).id == cliente.id){
                return false;
            }
        }
        clientes.add(cliente);
        totalClientes++;
        return true;
    }

    public boolean removerCliente(int idCliente) {
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            if (c.id == idCliente) {
                clientes.remove(i);
                totalClientes--;
                return true;
            }
        }
        return false;
    }

    public boolean realizarVenda(String placa, int idCliente, String dataVenda, String formaPagamento, double valor) {
        Veiculo veiculoEscolhido = null;
        Cliente clienteEscolhido = null;

        for (int i = 0; i < veiculos.size(); i++) {
            Veiculo veiculo = veiculos.get(i);
            if (veiculo.placa.equalsIgnoreCase(placa)) {
                if (veiculo.disponivel) {
                    veiculoEscolhido = veiculo;
                    break;
                }
            }
        }

        for (int i = 0; i < clientes.size(); i++) {
            Cliente cliente = clientes.get(i);
            if (cliente.id == idCliente) {
                clienteEscolhido = cliente;
                break;
            }
        }

        if (veiculoEscolhido != null || clienteEscolhido != null) {
            Venda venda = new Venda(veiculoEscolhido, clienteEscolhido, dataVenda, valor, formaPagamento);
            vendas.add(venda);
            veiculoEscolhido.mudarDisponibilidade(false);
            totalVendas++;
            return true;
            }
        return false;
    }

    public ArrayList<Veiculo> listarVeiculosDisponiveis() {
        ArrayList<Veiculo> disponiveis = new ArrayList<>();
        for (int i = 0; i < veiculos.size(); i++) {
            Veiculo veiculo = veiculos.get(i);
            if (veiculo.disponivel) {
                disponiveis.add(veiculo);
            }
        }
        return disponiveis;
    }

    public ArrayList<Venda> listarVendasRealizadas() {
        return vendas;
    }

    public String toString() {
        return String.format("Concessionaria{nome='%s', totalVeiculos=%d, totalClientes=%d, totalVendas=%d}",
                nome, totalVeiculos, totalClientes, totalVendas);
    }
}
