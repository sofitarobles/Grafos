package grafos;

public class Vertice {
	
	private int id;
	private String nombreDeLaEstacion;
	private TipoVertice tipo;

	public Vertice(int id, String nombreDeLaEstacion, TipoVertice tipo) {
		this.id = id;
		this.nombreDeLaEstacion = nombreDeLaEstacion;
		this.tipo = tipo;
	}

	public int getId() {
		return id;
	}
	
    public String getNombreDeLaEstacion() {
        return nombreDeLaEstacion;
    }
    
    public TipoVertice getTipo() {
        return tipo;
    }
	
	
	

}
