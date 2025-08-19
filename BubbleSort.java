import java.util.*;
public class BubbleSort<T> {
    private void troca(T[] array, int i, int j){
            T temp = array[i];
            array[i] = array[j];
            array[j] = temp;
    }   

    public T[] sort(T[] array, Comparator<T> comparator){
        int n = array.length;
        for(int fase=1;fase<n;fase++){
            for(int j=0;j<n-fase;j++){
                if(comparator.compare(array[j],array[j+1]) >0){
                    troca(array, j, j+1);
                }// fim if
            }// fim for j
        }// fim for fase
        return array;
    } 
    public T[] sort(T[] array){
        return sort(array, (a,b)->((Comparable<T>) a).compareTo(b));
    }
}