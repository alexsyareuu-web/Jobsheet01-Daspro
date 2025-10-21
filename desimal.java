import java.util.Scanner;
public class desimal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("input bilangan desimal :");
        int desimal = sc.nextInt();

        int satuan = (desimal % 10);
        int puluhan = (desimal/10) % 10;
        int ratusan = (desimal/100) % 10;
        int ribuan = (desimal/1000) % 10;

        System.out.println("satuan = " + satuan);
        System.out.println("puluhan = " + puluhan);
        System.out.println("ratusan = " + ratusan);
        System.out.println("ribuan = " + ribuan);


        
    }

}
        
    
