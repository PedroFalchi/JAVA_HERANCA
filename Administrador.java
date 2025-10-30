package gerenciador_usuarios;

public class Administrador extends Usuario{
	
	//atributo específico
	private String nivelAcesso;

	public Administrador(String nome, String email, String senha, boolean ativo, String nivelAcesso) {
		super(nome, email, senha, ativo);
		this.nivelAcesso = nivelAcesso;
	}
	
	//método específico
	public void deletarConta(String emailUsuario) {
		//lógica de segurança / regra de negócio aqui...
		//.....
		System.out.println("\nADMIN (" + this.nivelAcesso + "): Conta do usuário " + emailUsuario + "deletada com sucesso!");
	}
	

}
