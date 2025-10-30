package gerenciador_usuarios;

public class SistemaTeste {
	public static void main(String[] args) {
		
		System.out.println("--- Criando Usuários no Sistema ---");
		
		//1. Instância do Cliente
		Cliente joao = new Cliente("João Silva", "joao@gmail.com", "12345xx", true, 0);
		
		//2. Instância do Administrador
		Administrador ana = new Administrador("Ana Torres", "ana@mail.com", "321xx", true, "Master");
		
		//3. Instância de Funcionário
		Funcionario pedro = new Funcionario("Pedro Lima", "pedro@mail.com", "134xx", true, "F007", "Desenvolvimento");
		
		
		System.out.println("\n --- Ações Específicas ---");
		
		
		//joao (Cliente) faz ação específica de Cliente
		joao.fazerPedido();
		joao.visualizarPerfil();
		
		//pedro (Funcionario) faz ação específica de Funcionario
		pedro.registrarPonto();
		pedro.visualizarPerfil();
		
		ana.deletarConta("conta_teste@mail.com");
		
		System.out.println("\nSucesso: O conceito de HERANÇA evita a repetição de código!");
		
	}

}
