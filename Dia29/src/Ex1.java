import java.util.Scanner;
public class Ex1 {
    public static void main(String[] args) throws Exception {
        Scanner leia = new Scanner(System.in);
        double num;
        System.out.println("Fale um número");
        num = leia.nextDouble();
      if (num < 9 && num >0) {
        System.out.println("Valor correto");
      }
      else{
        System.out.println("Valor incorreto"); 
      }
        leia.close();
    }
}
