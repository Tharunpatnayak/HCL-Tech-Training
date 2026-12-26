import java.util.*;
import java.util.stream.*;

class Product
{
    int id;
    String name;
    double price;

    Product(int id, String name, double price)
    {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString()
    {
        return "ID: " + id + ", Name: " + name + ", Price: " + price;
    }

    @Override
    public boolean equals(Object obj)
    {
        if(this == obj)
            return true;

        if(!(obj instanceof Product))
            return false;

        Product p = (Product)obj;
        return id == p.id && name.equals(p.name) && price == p.price;
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(id, name, price);
    }
}

class ProductStreamDemo
{
    public static void main(String[] args)
    {
        List<Product> products = Arrays.asList(
            new Product(1, "Laptop", 75000),
            new Product(2, "Mouse", 500),
            new Product(3, "Keyboard", 1500),
            new Product(4, "Monitor", 12000),
            new Product(2, "Mouse", 500),
            new Product(5, "USB", 800),
            new Product(6, "Headphones", 2500),
            new Product(5, "USB", 800)
        );

        System.out.println("Unique Product Details:");

        products.stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("\nProducts whose price is less than 1000:");

        products.stream()
                .distinct()
                .filter(p -> p.price < 1000)
                .forEach(System.out::println);
    }
}