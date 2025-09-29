import java.util.Scanner;
class Product{
    private int id;
    private int nc;
    private double price;
    
    public Product(int id,int nc,double price){
        this.id=id;
        this.nc=nc;
        this.price=price;
    }
    public void display(){
        System.out.println("Product id: "+id);
        System.out.println("Product name code: "+nc);
        System.out.println("Product Price: ₹"+price);
    }
}
public class ProductSys{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int id=s.nextInt();
        int nc=s.nextInt();
        double price=s.nextDouble();
        Product mp=new Product(id,nc,price);
        mp.display();
        s.close();
    }

}
