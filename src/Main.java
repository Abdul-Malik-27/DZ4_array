
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        Random random = new Random();

/*      ----------------------------- 11.138
        int[] days = new int[31];

        for (int i = 0; i < days.length; i++) {
            days[i] = random.nextInt(30, 45);
            System.out.print(days[i] + " ");
        }

        int a = 0;
        int b = 0;

        for (int i = 0; i < days.length; i++) {
            if (days[a] < days[i]) {
                a = i;
            } else if (days[b] < days[i]){
                b = i;
            }
        }
        System.out.println();
        System.out.println("Самый теплый день №1: " + a);
        System.out.println("Самый теплый день №2: " + b);

 */

/*      --------------------------- 11.139
        int[] home = new int[15];
        for (int i = 0; i < home.length; i++) {
            home[i] = random.nextInt(1, 50);
            System.out.print(home[i] + " ");
        }

        int a = 0;
        int b = 0;

        for (int i = 0; i < home.length; i++) {
            if (home[a] > home[i]) {
                a = i;
            } else if (home[b] > home[i]){
                b = i;
            }
        }
        System.out.println();
        System.out.println("Этаж с наименьшим количеснвом людей №1: " + a);
        System.out.println("Этаж с наименьшим количеснвом людей №2: " + b);

 */

/*      ----------------------------- 11.125
        int[] array = new int[50];

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1, 27);
            System.out.print(array[i] + " ");
        }

        int min = 0;
        int max = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[min] > array[i]) {
                min = i;
            }
            if (array[max] < array[i]) {
                max = i;
            }
        }
        System.out.println();
        System.out.println("max > min не более чем на 25: " + (array[max] <= array[min]+25));
        System.out.println("min < max более чем в 2 раза: " + (array[min] < array[max]/2));

 */

/*      ---------------------------- 11.124
        int[] array = new int[10];

        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1, 30);
            System.out.print(array[i] + " ");
        }

        System.out.println();
        int min = 0;
        int max = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[min] > array[i]) min = i;
            if (array[max] < array[i]) max = i;
        }

        System.out.println("Minimum: " + array[min]);
        System.out.println("Maximum: " + array[max]);

 */
/*      ---------------------- 11.71
        int[] ocenki = {2, 3, 5, 4, 3, 3, 4, 5, 5, 5};
        int four = 0;
        int five = 0;

        for (int i = 0; i < ocenki.length; i++) {
            if (ocenki[i] == 4) four++;
            if (ocenki[i] == 5) five++;
        }
        System.out.println("Four: " + four);
        System.out.println("Five: " + five);

 */
/*      -------------------------- 11.71
        int[] array = {3, -5, -7, -4, 1, 1, -3, 3, 6, 9};
        int minus = 0;
        int plus = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] < 0) minus++;
            else plus++;
        }
        System.out.println("Minus: " + minus);
        System.out.println("Plus: " + plus);

 */
/*      ------------------------------ 11.77
        int[] array = new int[20];
        for (int i = 0; i < array.length; i++) {
            array[i] = random.nextInt(1, 20);
            System.out.print(array[i] + " ");
        }
        System.out.println();
        int num = 0;
        for (int i = 0; i < array.length - 1; i++) {
            if (array[i] % 2 == 0 && array[i+1] % 2 == 0) {
                num++;
            }
        }
        System.out.println("Kolichestvo par: " + num);

 */

 //     ----------------- Максимальное и минимальное значение двумерного массива
        int[][] array = {{1, 2, 3},
                         {4, 5, 6},
                         {7, 8, 9}};

        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < array.length; i++) {
            for (int k = 0; k < array[i].length; k++) {
                if (min > array[i][k]) min = array[i][k];
                if (max < array[i][k]) max = array[i][k];
            }
        }
        System.out.println();
        System.out.println("MAX: " + max + "  MIN: " + min);
        System.out.println();
        System.out.println();

//      ------------------------- Перевернуть массив
        int[][] arrayStolbci = new int[3][3];
        for (int i = 0; i < array.length; i++) {
            for (int k = 0; k < array[i].length; k++) {
                arrayStolbci[k][i] = array[i][k];
            }
        }
        for (int i = 0; i < arrayStolbci.length; i++) {
            for (int k = 0; k < arrayStolbci[i].length; k++) {
                System.out.print(arrayStolbci[i][k] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();

//      --------------------------- Диагонали двумерного массива
        int num = 0;
        int num2 = 0;

        for (int i = 0, k = 0; i < arrayStolbci.length; i++, k++) {
            num += arrayStolbci[i][k];
        }
        for (int i = arrayStolbci.length - 1, k = 0; i >= 0; i--, k++) {
            num2 += arrayStolbci[i][k];
        }
        System.out.println("Diagonal 1: " + num);
        System.out.println("Diagonal 2: " + num2);

    }
}
