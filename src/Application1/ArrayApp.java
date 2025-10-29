package Application1;

public class ArrayApp {
    public static void main(String[] args) {

        int [] arrData = new int[10];
        int [] arrData2 = {46,458,48,457,48,69,29};

        arrData[0] = 1;
        arrData[1] = 2;
        arrData[2] = 3;
        arrData[3] = 4;
        arrData[4] = 5;


        for (int i = 0; i < arrData.length; i++) {
            System.out.println(arrData[i]);
            if (arrData[i] == 5) {
                break;
            }
        }

        int key = 5;
        for (int i = 0; i < arrData.length; i++) {
            if (arrData[i] == key) {
                System.out.println("Key ditemukan pada indeks ke " + i);
            }
        }

        int temp;
        for (int i = 0; i < arrData2.length-1; i++) {
            for (int j = 0; j < arrData2.length-i-1; j++) {

            if (arrData2[j] > arrData2[j+1]) {
                temp = arrData2[j];
                arrData2[j] = arrData2[j+1];
                arrData[j+1] = temp;

            }

            }
           

        }
            System.out.println();

            for (int i = 0; i < arrData2.length; i++) {
                System.out.print(arrData2[i]);
            }
    }
}
