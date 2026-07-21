package clearminds.cuentas;

public class Cuenta {
	
	
	//---Atributos y encapsulamiento
	private String id;
	private String tipo;
	private float saldo;
	
	
	
	//--- Get y Set
	public String getId() {	return id;	}
	
	
	public String getTipo() 			{	return tipo;		}	
	public void setTipo(String tipo)	{	this.tipo = tipo;	}
	
	public float getSaldo() 			{	return saldo;		}
	public void setSaldo(float saldo) 	{	this.saldo = saldo;	}
	
	
	
	//--- Constructores
	public Cuenta (String id) {
		this.id = id;
	}
	
	
	public Cuenta (String id, String tipo, float saldo ) {
		this.id = id;
		this.tipo = tipo;
		this.saldo = saldo;
	}
	
	
	
	//---Metodos
	public void imprimir() {
		System.out.println("            CUENTA            ");
		System.out.println("******************************");
		System.out.println("Numero de Cuenta: " + id);
		System.out.println("Tipo:             " + tipo);
		System.out.println("Saldo:            " + saldo);
		System.out.println("******************************\n");		
	}
	
	
	public void imprimirConMiEstilo() {
		System.out.println("------ INFORMACION DE CUENTA ------");
		System.out.println("---Numero de Cuenta: " + id);
		System.out.println("---Tipo:             " + tipo);
		System.out.println("---Saldo:            " + saldo);
		System.out.println("------ x ---- x --- x ---- x ------\n");
	}
	

}//principal
