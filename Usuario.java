package gerenciador_usuarios;

public class Usuario {
	
	//atributos
	
	private String nome;
	private String email;
	private String senha;
	private boolean ativo;
	
	//construtor
	
	public Usuario(String nome, String email, String senha, boolean ativo) {
		super();
		this.nome = nome;
		this.email = email;
		this.senha = senha;
		this.ativo = ativo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public boolean isAtivo() {
		return ativo;
	}

	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}
	
	
	//Métodos Comuns (e Públicos)
	
	public void login() {
		System.out.println(nome + "(" + email + ") efetuou login no sistema!");
		}
	
	public void visuaizarPerfil() {
		System.out.println("Visualizando o perfil do usuário: " + nome);
		}

	public void visualizarPerfil() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
	
	
	
	
	

}
