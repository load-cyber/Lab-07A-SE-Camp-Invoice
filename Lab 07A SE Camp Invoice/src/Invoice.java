import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private List<LineItem> items = new ArrayList<>();

    public void addItem(LineItem item) {
        items.add(item);
    }

    public double getTotalAmount() {
        return items.stream().mapToDouble(LineItem::getTotal).sum();
    }

    public String generateInvoice() {
        StringBuilder sb = new StringBuilder();
        sb.append("INVOICE\n\n");
        sb.append(String.format("%-15s %-5s %-7s %-7s\n", "Item", "Qty", "Price", "Total"));
        sb.append("------------------------------------------------\n");
        for (LineItem item : items) {
            sb.append(item.toString()).append("\n");
        }
        sb.append("\nTOTAL DUE: $").append(String.format("%.2f", getTotalAmount()));
        return sb.toString();
    }
}
