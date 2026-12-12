
class Product
{
    int productId;
    String productName;
    double price;
    int quantity;

    Product()
    {
        productId = 0;
        productName = "Unknown";
        price = 0;
        quantity = 0;
    }

    Product(int productId, String productName,
            double price, int quantity)
    {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    void setProductId(int productId)
    {
        this.productId = productId;
    }

    int getProductId()
    {
        return productId;
    }

    void setProductName(String productName)
    {
        this.productName = productName;
    }

    String getProductName()
    {
        return productName;
    }

    void setPrice(double price)
    {
        this.price = price;
    }

    double getPrice()
    {
        return price;
    }

    void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }

    int getQuantity()
    {
        return quantity;
    }

    void display()
    {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    public String toString()
    {
        return productId + " " + productName + " "
                + price + " " + quantity;
    }
}

class Test10
{
    public static void main(String args[])
    {
        Product p1 = new Product();
        Product p2 = new Product(101, "Laptop", 55000, 5);

        p1.setProductId(102);
        p1.setProductName("Mobile");
        p1.setPrice(25000);
        p1.setQuantity(10);

        p1.display();
        System.out.println(p2);

        System.out.println("Hashcode: " + p1.hashCode());
        System.out.println("Hashcode: " + p2.hashCode());
    }
}
