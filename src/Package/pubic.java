package Package;

/*Сегодня начинаю снова изучаь Java
 * Примитивы изучены так, что начинаю
 * вспоминать "if-else" и его вложение
 * Все задания беру с курсов, которые когда покупал,
 * но забросил
 * Также буду выкладывать это на GitHub,
 * чтобы я видел свой прогресс
 */

public class pubic {
	public static void main (String args[]) {
		
	/*Упражнение 1.
	 * В этом упражнении есть только "if"
	 */
		
		int count = 50;
		
		if (count < 100) {
			System.out.println("мало");
		}
		
		System.out.println();
		
		/*Ниже приведен другой пример,
		 * чтобы показать, что код работает верно
		 */
		
		int count1 = 150;
		
		if(count1 < 100) {
			System.out.println("мало");
		}
		
		System.out.println();
		
		/*Упражнение 2.
		 * В этом упражнении добавляем "else"
		 */
		
		int count2 = 150;
		
		if (count2 < 100) {
			System.out.println("мало");
		} else {
			System.out.println("много");
		}
		
		System.out.println();
		
		/*Упражнение 3.
		 * Тут уже добавляем вложение "else-if"
		 */
		
		int count3 = 150;
		
		if (count3 < 100) {
			System.out.println("мало");
		} else if (count3 < 200) {
			System.out.println("средне");
		} else {
			System.out.println("много");
		}
		
		System.out.println();
		
		/*Ниже показаны другие примеры,
		 * чтобы показать, что код рабоатет верно
		 */
		
		int count4 = 50;
		
		if (count4 < 100) {
			System.out.println("мало");
		} else if (count3 < 200) {
			System.out.println("средне");
		} else {
			System.out.println("много");
		}
		
		System.out.println();
		
		int count5 = 250;
		
		if (count5 < 100) {
			System.out.println("мало");
		} else if (count5 < 200) {
			System.out.println("средне");
		} else {
			System.out.println("много");
		}
	}

}
