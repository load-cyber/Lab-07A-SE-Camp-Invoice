public class LineItem {
    private int quantity;
    private Product product;

    public LineItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public double getTotal() {
        return product.getUnitPrice() * quantity;
    }

    @Override
    public String toString() {
        return String.format("%-15s %-5d $%-7.2f $%-7.2f",
                product.getName(), quantity, product.getUnitPrice(), getTotal());
    }
}
