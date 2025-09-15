
public class utente {
	private String nome;
	private String genero;
	private int idade;
	private float altura;
	private int peso;
	/**
	 * @param nome
	 * @param genero
	 * @param idade
	 * @param altura
	 * @param peso
	 */
	public utente(String nome, String genero, int idade, float altura, int peso) {
		this.nome = nome;
		this.genero = genero;
		this.idade = idade;
		this.altura = altura;
		this.peso = peso;
	}
	/**
	 * @return the idade
	 */
	public int getIdade() {
		return idade;
	}
	/**
	 * @param idade the idade to set
	 */
	public void setIdade(int idade) {
		this.idade = idade;
	}
	/**
	 * @return the altura
	 */
	public float getAltura() {
		return altura;
	}
	/**
	 * @param altura the altura to set
	 */
	public void setAltura(float altura) {
		this.altura = altura;
	}
	/**
	 * @return the peso
	 */
	public int getPeso() {
		return peso;
	}
	/**
	 * @param peso the peso to set
	 */
	public void setPeso(int peso) {
		this.peso = peso;
	}
	/**
	 * @return the nome
	 */
	public String getNome() {
		return nome;
	}
	/**
	 * @return the genero
	 */
	public String getGenero() {
		return genero;
	}
	@Override
	public String toString() {
		return "utente [nome=" + nome + ", genero=" + genero + ", idade=" + idade + ", altura=" + altura + ", peso="
				+ peso + "]";
	}
	
	 public static double calcularIMC(double peso, double altura) {
		double peso1 = peso/(altura*altura);
		return peso1;
		 
	 }
	 
	 public static double imprimir(double peso1) {
		 return peso1;
	 }
}
