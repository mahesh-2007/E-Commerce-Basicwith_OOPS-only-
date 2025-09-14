import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
  int ch = 0 ;

        Scanner sc = new Scanner(System.in);
        Order or =new Order();
        while(ch!=6){
            System.out.println("1. Add Digital Product\n" +
                    "2. Add Physical Product\n" +
                    "3. Show Order Details\n" +
                    "4. Pay with Credit Card\n" +
                    "5. Pay with UPI\n"  +
                    "6. Exit\n");
            ch = sc.nextInt();
            switch(ch) {
                case 1:
                    System.out.println("Enter Product id:");
                    int id = sc.nextInt();
                    System.out.println("Enter Product name:");
                    sc.nextLine();
                    String name = sc.nextLine();
                    System.out.println("Enter Product price:");
                    double price = sc.nextDouble();

                    Product dp = new digitalProduct(id,name,price);
                    or.addProduct(dp);
                    dp.deliver();
                    break;
                case 2:
                    System.out.println("Enter Product id:");
                    int i = sc.nextInt();
                    System.out.println("Enter Product name:");
                    sc.nextLine();
                    String n = sc.nextLine();
                    System.out.println("Enter Product price:");
                    double p = sc.nextDouble();

                    Product pp = new PyshicalProduct(i,n,p);
                    or.addProduct(pp);
                    pp.deliver();
                    break;
                case 3:
                    or.showOrderDetails();
                    break;
                case 4:
                    Payment cc = new CreditCardPayment();
                    cc.pay(or.calculateTotal());
                                        break;
                case 5:
                    Payment upi = new UPIPayment();
                    upi.pay(or.calculateTotal());
                    break;
                case 6:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }

    }}

 class Product{
        private int id ;
      private String name;
      private double price;

        public Product(int id , String name , double price){
            this.id = id;
            this.name = name ;
            this.price = price;
        }

      public int getId(){
            return id;
        }
      public String getName(){
            return name;
        }
      public  double getPrice(){
            return price;
        }
       public void deliver(){
            System.out.println("Delivering the product: " + name);
        }
     public void setId(int id) {
         this.id = id;
     }
     public void setName(String name) {
         this.name = name;
     }
     public void setPrice(double price) {
         this.price = price;
     }



    }
    class digitalProduct extends Product{
        public digitalProduct(int id, String name, double price) {
            super(id, name, price);
        }

        @Override
        public void deliver() {
            System.out.println("Delivering via download link");
        }
    }
    class PyshicalProduct extends Product{
        public PyshicalProduct(int id, String name, double price) {
            super(id, name, price);
        }

        @Override
    public void deliver() {
        System.out.println("Shipping to customer address");
    }
}
   class Order{

       ArrayList<Product> products = new ArrayList<>();
       void addProduct(Product p){
              products.add(p);
           System.out.println("Product Added : "+ p.getName());
       }


       void  showOrderDetails(){
           System.out.println("THE ORDER DETAILS :");
           for (Product item : products) {
               System.out.println("The " + item.getName().concat(" is $"+ item.getPrice()));
           }
       }


       public double calculateTotal(){
           double total = 0.0;
           for (Product p : products) {
               total += p.getPrice();
           }
           return total;
           }
       }
    interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    public void pay(double amount) {
        System.out.println("This is amount : "+ amount +" Via Creditcard");
    }
}
class UPIPayment implements Payment {
    public void pay(double amount) {
        System.out.println("This is amount : "+ amount +" Via UPI");
    }
}




