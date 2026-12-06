package repasoExamen;

public class EjercicioFor2 {

	public static void main(String[] args) {

		for (int i = 2; i < 22; i++) {
			if (i % 2==0) {
				System.out.println(i);
			}
		}
		System.out.println();
		
		int contador=0;
		for (int i = 1; i < 11; i++) {
			contador=contador+i;
		}
		System.out.println(contador);
	}

}
