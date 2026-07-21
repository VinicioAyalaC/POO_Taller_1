package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		
		
		// 1. Creación de instancias con diferentes constructores
		Cuenta cuenta1 = new Cuenta("03476");
		cuenta1.setSaldo(675);
		
		Cuenta cuenta2 = new Cuenta("03476", "C", 98);
		
		Cuenta cuenta3 = new Cuenta("03476");
		cuenta3.setTipo("C");
		
		
		
		// 2. Visualización inicial
		System.out.println("-------- Valores Iniciales ---------");
		cuenta1.imprimir();
		cuenta2.imprimir();
		cuenta3.imprimir();
		
		
		
		// Reto: modificar saldos y tipos, mostrar
		cuenta1.setSaldo(123);
		cuenta1.setTipo("X");
		
		cuenta2.setSaldo(345);
		cuenta2.setTipo("Y");
		
		cuenta3.setSaldo(246);
		cuenta3.setTipo("Z");
		
		
		System.out.println("-------- Saldos modificados ---------");
		cuenta1.imprimir();
		cuenta2.imprimir();
		cuenta3.imprimir();
		
		
		
		
		
		
		

	}//fin main

}//fin principal
