package repasoExamen;

public class Funcion1 {

	public static void main(String[] args) {

		System.out.println(sumar(4, 2));
		System.out.println(doble(8));
		System.out.println(esMayor(5,6));
		System.out.println(cuadrado(4));
		System.out.println(esPar(5));

	}

	public static int sumar(int num1, int num2) {

		int suma = num1 + num2;

		return suma;
	}
	public static int doble(int num) {
		int doble = num*2;
		return doble;
	}
	
	public static boolean esMayor(int num1, int num2) {
		if (num1>num2) {
			return true;
		}else {
			return false;
		}
	}
	
	public static int cuadrado(int num) {
		int cuadrado=num*num;
		return cuadrado;
	}
	public static boolean esPar(int num) {
		boolean variable=false;
		if (num%2==0) {
			 variable=true;
		}
		return variable;
	}
	
}
