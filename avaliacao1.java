import java.util.Scanner;

public class avaliacao1 {
    public static void main(String[] args) {
        Scanner scanner= new Scanner(System.in);
        Double[] notas= new Double[8];
//Receber as notas
        System.out.println(" Digite as notas do aluno:");
        for (int i=0; i; notas.length; i++){
            System.out.println("Nota"+( i +1)+":");
            notas[i]=scanner.nextDouble();
        }
//calcular média bimestral
        double bimestral1=(notas[0]+notas[1])/2;
        double bimestral2=(notas[2]+notas[3])/2;
        double bimestral3=(notas[4]+notas[5])/2;
        double bimestral4=(notas[6]+notas[7])/2;

//media semestral
        double semestre1=(bimestral1+bimestral2)/2;
        double semestre2=(bimestral3+bimestral4)/2;

//media final
        double mediaFinal=(semestre1+semestre2)/2;
//exibe os resultados
        System.out.printf("1º Bimestre:%.1f%n", bimestral1);
        System.out.printf("2º Bimestre:%.1f%n", bimestral2);
        System.out.printf("1ºsemestre: %.1f%n",semestre1);
        System.out.println("--------");
        System.out.printf("3º Bimestre:%.1f%n", bimestral3);
        System.out.printf("4º Bimestre:%.1f%n", bimestral4);
        System.out.printf("2ºsemestre:%.1f%n", semestre2);
        System.out.println("--------");
        System.out.printf("Media Final:%.1f%n", mediaFinal);
        scanner.close();
    }
}
