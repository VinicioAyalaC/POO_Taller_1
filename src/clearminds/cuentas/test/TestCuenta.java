package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		
		
		// 1. Creación de instancias con diferentes constructores
		Cuenta cuenta1 = new Cuenta("03476");
		cuenta1.setSaldo(675);
		
		Cuenta cuenta2 = new Cuenta("03477", "C", 98);
		
		Cuenta cuenta3 = new Cuenta("03478");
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
		
		
		
		// Reto: Cree tres cuentas adicionales		
		Cuenta cuenta4 = new Cuenta("00122");
		Cuenta cuenta5 = new Cuenta("00123", "K", 77); 
		Cuenta cuenta6 = new Cuenta("00124", "P", 88);
		
		cuenta4.imprimirConMiEstilo();
		cuenta5.imprimirConMiEstilo();
		cuenta6.imprimirConMiEstilo();
		
		

	}//fin main

}//fin principal
