import java.util.Scanner;

public class Main {

    public static void main(String args[]) {

        Scanner entrada = new Scanner(System.in);

        float soma = 0;
        //cria vetor
       float[] notas = new float[5];
       for(int i=0; i<5; i++){
           System.out.println("informe a nota" +(i+1));
           //armazena o vetor na posição 1 do vetor
           notas[i] = entrada.nextFloat();
           //soma a nota
           soma += notas[i];

       }




    }
}
