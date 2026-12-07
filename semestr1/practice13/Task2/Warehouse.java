package semestr1.practice13.Task2;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Warehouse {
    private HashMap<String, Product> catalog = new HashMap<>();
    private HashMap<String, Integer> stock = new HashMap<>();

    public boolean addProduct(Product p, int initialQty){
        if (p == null || initialQty < 0 || catalog.containsKey(p.getSku())){
            return false;
        }
        catalog.put(p.getSku(), p);
        stock.put(p.getSku(), initialQty);
        return true;
    }

    public Product getProduct(String sku){
        return catalog.get(sku);
    }

    public boolean restock(String sku, int amount){
        if (catalog.containsKey(sku) && amount > 0){
            stock.put(sku, stock.getOrDefault(sku,0) + amount);
            return true;
        }
        return false;
    }

    public boolean sell(String sku, int qty){
        if (qty > 0 && stock.getOrDefault(sku,0) >= qty){
            stock.put(sku, stock.get(sku) - qty);
            return true;
        }
        return false;
    }

    public int removeOutOfStock(){
        int removed = 0;
        Iterator<Map.Entry<String, Integer>> it = stock.entrySet().iterator();
        while(it.hasNext()){
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() == 0){
                catalog.remove(entry.getKey());
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public double getTotalInventoryValue(){
        double total = 0;
        for (Map.Entry<String, Integer> entry : stock.entrySet()){
            total += catalog.get(entry.getKey()).getPrice() * entry.getValue();

        }
        return total;
    }

    public HashMap<String, Integer> getStockCopy(){
        return new HashMap<>(stock);
    }
}
