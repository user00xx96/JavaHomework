package semestr1.practice13.Task2;

public class Product {
    private String sku;
    private String name;
    private double price;


    public Product(String sku, String name, double price) {
       if (price > 0){
            this.price = price;
       }
       else{
           this.price = 1;
       }
        this.sku = sku;
        this.name = name;
    }

    public String getSku(){
        return sku;
    }

    public String getName(){
        return name;
    }

    public double getPrice(){
        return price;
    }

    @Override
    public String toString(){
        return sku + " (" + name + ")";
    }
}
