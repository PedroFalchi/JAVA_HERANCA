package gerenciador_usuarios;

public class Funcionario extends Usuario{
	
	//atributos específicos do Funcionário
	private String matricula;
	private String setor;
	
	
	public Funcionario(String nome, String email, String senha, boolean ativo, String matricula, String setor) {
		super(nome, email, senha, ativo);
		this.matricula = matricula;
		this.setor = setor;
	}
	
	//método específico do funcionário
	public void registrarPonto() {
		//...........
		System.out.println(super.getNome() + " (Matrícula: " + matricula + ") registrou o ponto!");
	}
	
	@Override
	public void visualizarPerfil() {
		System.out.println("\nFuncionário: Visualizando perfil de: " + super.getNome() + "Setor: " + setor + ".Matrícula: " + matricula);
		
	}

}
