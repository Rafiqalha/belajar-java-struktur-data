package Praktikum_6;

public class AdvanceSortApp {
    public static void main(String[] args) {

        AdvanceSort sort = new AdvanceSort(10);

        sort.insert(20);
        sort.insert(80);
        sort.insert(50);
        sort.insert(10);
        sort.insert(60);
        sort.insert(70);
        sort.insert(40);
        sort.insert(30);

        sort.ShellSort();
        sort.display();

        sort.recQuickSort(0, 5);
        sort.display();

    }
}
