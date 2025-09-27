import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        double ValB;
        int num;
        System.out.println("Qual o valor da bolsa?");
        ValB = leia.nextDouble();
        System.out.println("Quanto tempo de estágio em meses?");
        num = leia.nextInt();

      if (ValB >=750 &&  ValB <= 950 && num >= 24 ) {
        System.out.println("Participará do treinamento");
      }
      else{
        System.out.println("Não participará do treinamento");
      }
        leia.close();
    }
}
