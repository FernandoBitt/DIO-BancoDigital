import java.util.ArrayList;
import java.util.List;

public class Banco {

	private String nome;
	private List<Conta> contas;
	private List<Cliente> clientes;

	public Banco(String nome) {
		this.nome = nome;
		this.contas = new ArrayList<>();
		this.clientes = new ArrayList<>();
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public List<Conta> getContas() {
		return contas;
	}

	public void setContas(List<Conta> contas) {
		this.contas = contas;
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void setClientes(List<Cliente> clientes) {
		this.clientes = clientes;
	}

	public void adicionarConta(Conta conta) {
		this.contas.add(conta);
	}

	public void adicionarCliente(Cliente cliente) {
		if (!clienteExiste(cliente)) {
			this.clientes.add(cliente);
		}
	}

	private boolean clienteExiste(Cliente cliente) {
		for (Cliente c : clientes) {
			if (c.getNome().equals(cliente.getNome())) {
				return true;
			}
		}
		return false;
	}

	public void listarContas() {
		System.out.println("=== Lista de Contas do Banco " + this.nome + " ===");
		for (Conta conta : contas) {
			System.out.println("----------------------------");
			System.out.println("Titular: " + conta.cliente.getNome());
			System.out.println("Agência: " + conta.getAgencia());
			System.out.println("Número: " + conta.getNumero());
			System.out.println("Tipo: " + (conta instanceof ContaCorrente ? "Conta Corrente" : "Conta Poupança"));
		}
	}

	public void listarClientes() {
		System.out.println("=== Lista de Clientes do Banco " + this.nome + " ===");
		for (Cliente cliente : clientes) {
			System.out.println("Cliente: " + cliente.getNome());
		}
	}
}
