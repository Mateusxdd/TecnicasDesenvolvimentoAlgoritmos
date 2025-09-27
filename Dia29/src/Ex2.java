import java.util.Scanner;
public class Ex2 {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        String turno;
        int num;
        System.out.println("Qual turno você trabalha? N = noturno // D = Diurno");
        turno = leia.nextLine();
        System.out.println("Quantas horas de trabalho?");
        num = leia.nextInt();
        double res;

      if (turno.toUpperCase().equals("N")) {
        System.out.println("Turno noturno ");
        res = 45 * num;
        System.out.println("Salário = R$" + res);
      }
      else{
        System.out.println("turno diurno");
        res = 37.50 * num;
        System.out.println("Salário = R$" + res);
      }
        leia.close();
    }
}
