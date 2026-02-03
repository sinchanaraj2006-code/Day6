class Product {
    private double price;
    private int stock;

    // Constructor
    Product(double price, int stock) {
        setPrice(price);
        setStock(stock);
    }

    void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Price must be positive");
        }
    }

    void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
        } else {
            System.out.println("Stock cannot be negative");
        }
    }

    double getPrice() {
        return price;
    }

    int getStock() {
        return stock;
    }

    public static void main(String[] args) {
        Product product = new Product(29.99, 100);
        System.out.println("Price: $" + product.getPrice() + ", Stock: " + product.getStock());
        product.setPrice(-10.0); // invalid
        product.setStock(-5); // invalid
        product.setPrice(39.99);
        product.setStock(150);
        System.out.println("Updated Price: $" + product.getPrice() + ", Stock: " + product.getStock());
    }
}