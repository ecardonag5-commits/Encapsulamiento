package Encapsulacion;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("1. PERSONAS");
		Persona p1 = new Persona("Esau", "Cardona", 20);
		Persona p2 = new Persona("Victor", "Cardona", 59);
		Persona p3 = new Persona("Rosa", "Godoy", 55);
		
		p1.mostrar ();
		p2.mostrar ();
		p3.mostrar ();
		
		System.out.println("2. RECTANGULO");
		Rectangulo r1 = new Rectangulo(7, 5);
		Rectangulo r2 = new Rectangulo(4, 6);
		
		System.out.println("Area r1:" + r1.area());
		System.out.println("Area r2:" + r2.area());
		
		if (r1.area() > r2.area()) {
			System.out.println("r1 tiene mayor area");
		} else {
			System.out.println("r2 tiene mayor area");
		}
		
		System.out.println("3.PRODUCTOS");
		Producto prod1 = new Producto("01", "Computadora", 7000);
		Producto prod2 = new Producto("02", "Bocina", 800);
		
		prod1.aplicarDescuento(10);
		prod2.aplicarDescuento(05);
		
		prod1.mostrar();
		prod2.mostrar();
		
		System.out.println("4. CUENTA");
		Cuenta cuenta = new Cuenta("Esau", 4900);
		
		cuenta.depositar(300);
		cuenta.retirar(200);
		cuenta.retirar(3000);
		
		cuenta.mostrarSaldo();
		
		System.out.println("5. LIBROS");
		Libro l1 = new Libro("Libro A", "Autor A", 150);
		Libro l2 = new Libro("Libro B", "Autor B", 250);
		Libro l3 = new Libro("Libro C", "Autor C", 400);
		
		 Libro[] libros = {l1, l2, l3};

	        for (Libro l : libros) {
	            l.mostrar();
	            if (l.esLargo()) {
	                System.out.println("Es un libro largo");
	            }
	        }
	    
	    System.out.println("\n6. CALCULADORA");
	    Calculadora calc = new Calculadora();

	    System.out.println("Suma: " + calc.sumar(10, 3));
	    System.out.println("Resta: " + calc.restar(10, 3));
	    System.out.println("Multiplicación: " + calc.multiplicar(10, 3));

	    System.out.println("División: " + calc.dividir(10, 0)); // prueba error    
	    
		System.out.println("7.FECHAS");
		Fecha f1 = new Fecha(27, 3, 2026);
		Fecha f2 = new Fecha(40, 3, 2026);
		Fecha f3 = new Fecha(29, 14, 2026);
		
		Fecha[] fechas = {f1, f2, f3};
		
		for (Fecha f : fechas) {
			f.mostrar();
			if (f.esValida()) {
				System.out.println("Fecha valida");
			}else {
				System.out.println("Fecha invalida");
			}
		}
		
			
		
	}

}
