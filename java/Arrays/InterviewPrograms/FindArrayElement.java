package Arrays;

public class FindArrayElement {

	public static void main(String[] args) {

		//int[] array = { 2, 4, 6, 8, 10, 12 };
		//int array[] = { 10, 20, 30, 40, 50 };

		int array[] = new int[] { 90,50, 109, 250, 22, 67,20,34 };
		int arraynumber = 250;


		//for (dataType variable : arrayOrCollection)
		for (int number : array) {
			if (number == arraynumber) {
				System.out.println("Number is present:	" + number);
				break;
			}
			else {
				System.out.println("Number is not present:	" + number);
			}
		}
	}
}
