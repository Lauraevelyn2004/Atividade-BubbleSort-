import java.time.LocalDate;
import java.util.*;
public class App {
    public static Pessoa[] vetorDePessoas() {
        return new Pessoa[]{
            new Pessoa("João", LocalDate.of(1990, 1, 1)),
            new Pessoa("Ana", LocalDate.of(1992, 2, 2)),
            new Pessoa("Maria", LocalDate.of(1995, 5, 5)),
            new Pessoa("Pedro", LocalDate.of(1993, 4, 4)),
            new Pessoa("Lucas", LocalDate.of(1991, 6, 6)),
            new Pessoa("Carlos", LocalDate.of(1988, 3, 3))
        };
    }
    public static void main(String[] args)  {
        Scanner leia = new Scanner(System.in);

        try {
            Integer[] vetorInteiros = carregarArquivo("numeros.txt");
            System.out.println("Array:"+Arrays.toString(vetorInteiros));
        } catch (Exception e) {
            System.out.println(e.toString());
        }
        
        /*  //Selection sort
        Pessoa[] vetorPessoas = vetorDePessoas(); 
        System.out.println("Pessoas antes de ordenar:"+
              Arrays.toString(vetorPessoas));
        SelectionSort<Pessoa> selectionSortPessoa = new SelectionSort<>();
        //Criar comparator por data de nascimento
        Comparator<Pessoa> comparadorData = (a,b) ->  
                b.getDataNascimento().compareTo(a.getDataNascimento());
        selectionSortPessoa.sort(vetorPessoas,comparadorData);
        System.out.println("Pessoas depois de ordenar:"+
              Arrays.toString(vetorPessoas)); 
    */
       
       //criar comparator por data de nascimento

       /* 
          Random rand = new Random();
        System.out.println("Tamanho do vetor:");
        int n = leia.nextInt();
        Integer[] vetor = new Integer[n];
        for (int i=0;i<n;i++)
            vetor[i] = rand.nextInt(100);
        
            System.out.println("Antes de ordenar:"+ 
                         Arrays.toString(vetor) );    
        BubbleSort<Integer> bsort = new BubbleSort<>();
        Comparator<Integer> comparaInt = (a,b) -> a.compareTo(b);
        bsort.sort(vetor, comparaInt);
        System.out.println("Depois de ordenar:"+ 
                         Arrays.toString(vetor) ); 
          */
        


    }
}