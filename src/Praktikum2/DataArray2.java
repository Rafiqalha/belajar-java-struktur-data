package Praktikum2;

public class DataArray2 {

    private Mahasiswa2[] mhs;
    private int nElemen;

    public DataArray2(int max) {
        mhs = new Mahasiswa2[max];
        nElemen = 0;
    }

    public void insert(long nim, String nama, String asal) {
        mhs[nElemen] = new Mahasiswa2(nim, nama, asal);
        nElemen++;
    }

    public void swap(int index1, int index2){
        Mahasiswa2 temp = mhs[index1];
        mhs[index1] = mhs[index2];
        mhs[index2] = temp;
    }

    public void bubbleSortbyNim(){
        for(int i = 0; i < nElemen; i++){
            for(int j = 0; j < nElemen-1; j++){
                if(mhs[i].getNim() < mhs[j].getNim()){
                    swap(i,j);
                }
            }
        }
    }

    public void selectionSortbyNim(){
        int minIndex;
        for(int i = 0; i < nElemen-1; i++){
            minIndex = i;
            for(int j = i + 1; j < nElemen; j++){
                if(mhs[j].getNim() < mhs[minIndex].getNim()){
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }

    }

    public void insertionSortbyName(){
        for(int curIn =  0; curIn < nElemen; curIn++){
            Mahasiswa2 temp = mhs[curIn];
            int i =  curIn;

            while(i > 0 && mhs[i - 1].getNama().compareTo(temp.getNama()) > 0){
                mhs[i] = mhs[i-1];
                i--;
            }
            mhs[i] = temp;
        }

    }

    public void selectionSortbyAsal(){
        int minIndex;
        for(int i = 0; i < nElemen-1; i++){
            minIndex = i;
            for(int j = i + 1; j < nElemen; j++){
                if(mhs[j].getAsal().compareTo(mhs[minIndex].getAsal()) < 0){
                    minIndex = j;
                }
            }
            swap(i, minIndex);
        }
    }

    public void display(){
        System.out.println("+-----------------+--------------------------------+----------------------+");
        System.out.printf("| %-15s | %-30s | %-20s |%n", "NIM", "NAMA", "ASAL");
        System.out.println("+-----------------+--------------------------------+----------------------+");

        for (int i = 0; i < nElemen; i++) {
            mhs[i].displayRow();
        }

        System.out.println("+-----------------+--------------------------------+----------------------+");
    }

}
