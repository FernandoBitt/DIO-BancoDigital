
public class Main {

	public static void main(String[] args) {
		// Criando o banco
		Banco banco = new Banco("Banco Digital");
		
		// Criando clientes
		Cliente venilton = new Cliente("Venilton", "123.456.789-00", "venilton@email.com");
		Cliente maria = new Cliente("Maria", "987.654.321-00", "maria@email.com");
		Cliente joao = new Cliente("João", "111.222.333-44", "joao@email.com");
		
		// Adicionando clientes ao banco
		banco.adicionarCliente(venilton);
		banco.adicionarCliente(maria);
		banco.adicionarCliente(joao);
		
		// Criando contas
		Conta ccVenilton = new ContaCorrente(venilton);
		Conta poupancaVenilton = new ContaPoupanca(venilton);
		Conta ccMaria = new ContaCorrente(maria);
		Conta poupancaJoao = new ContaPoupanca(joao);
		
		// Adicionando contas ao banco
		banco.adicionarConta(ccVenilton);
		banco.adicionarConta(poupancaVenilton);
		banco.adicionarConta(ccMaria);
		banco.adicionarConta(poupancaJoao);
		
		// Realizando operações
		ccVenilton.depositar(100);
		ccVenilton.transferir(50, poupancaVenilton);
		ccMaria.depositar(200);
		poupancaJoao.depositar(300);
		
		// Imprimindo extratos
		System.out.println("\n=== Extratos das Contas ===");
		ccVenilton.imprimirExtrato();
		poupancaVenilton.imprimirExtrato();
		
		// Imprimindo informações detalhadas de uma conta
		System.out.println();
		ccVenilton.imprimirInfosDetalhadas();
		
		// Listando todas as contas do banco
		System.out.println();
		banco.listarContas();
		
		// Listando todos os clientes do banco
		System.out.println();
		banco.listarClientes();
	}

}
