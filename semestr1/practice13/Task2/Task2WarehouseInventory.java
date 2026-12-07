package semestr1.practice13.Task2;

import java.util.Map;

public class Task2WarehouseInventory {
    public static void main(String[] args) {
        System.out.println("================ \uD83D\uDCE6 СКЛАД ТОВАРІВ (WAREHOUSE) ================");
        Warehouse warehouse = new Warehouse();
        warehouse.addProduct(new Product("SKU-1", "Ноутбук Lenovo", 28000.0), 3);
        warehouse.addProduct(new Product("SKU-2", "Мишка Logitech", 1200.0), 5);
        warehouse.addProduct(new Product("SKU-3", "Клавіатура Keychron", 3500.0), 2);
        warehouse.addProduct(new Product("SKU-4", "Кабель USB-C", 250.0), 4);
        System.out.println("Початкова вартість складу (" + warehouse.getStockCopy().size() + " позиції): " + warehouse.getTotalInventoryValue() + " грн");
        System.out.println();
        System.out.println("--- Операції руху товарів ---");
        warehouse.restock("SKU-2", 3);
        System.out.println("  ➕ Поповнення SKU-2 (+3 шт.) -> залишок: " + warehouse.getStockCopy().get("SKU-2"));
        warehouse.sell("SKU-1", 1);
        System.out.println("  ✅ Продаж SKU-1 (-1 шт.)     -> залишок: " + warehouse.getStockCopy().get("SKU-1"));
        warehouse.sell("SKU-3", 2);
        System.out.println("  ✅ Продаж SKU-3 (-2 шт.)     -> залишок: " + warehouse.getStockCopy().get("SKU-3"));
        warehouse.sell("SKU-4", 10);
        System.out.println("  ⚠\uFE0F Відхилено продаж SKU-4 (10 шт.) — на складі лише " + warehouse.getStockCopy().get("SKU-4") + " шт.!");
        warehouse.sell("SKU-4", 4);
        System.out.println("  ✅ Продаж SKU-4 (-4 шт.)     -> залишок: " + warehouse.getStockCopy().get("SKU-4"));

        String names = "";
        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            if (entry.getValue() == 0) {
                if (names.equals("")) {
                    names = entry.getKey();
                }
                else {
                    names += ", " + entry.getKey();
                }
            }
        }

        System.out.println();
        System.out.println("--- Очищення нульових залишків через Iterator ---");
        int removed = warehouse.removeOutOfStock();
        System.out.println("  \uD83D\uDDD1\uFE0F Видалено позицій із залишком 0: " + removed + " (" + names + ")");
        System.out.println("  • Активних позицій залишилось: " + warehouse.getStockCopy().size());

        for (Map.Entry<String, Integer> entry : warehouse.getStockCopy().entrySet()) {
            Product p = warehouse.getProduct(entry.getKey());
            double sum = p.getPrice() * entry.getValue();
            System.out.println(p + ": " + entry.getValue() + " шт. x " + p.getPrice() + " = " + sum+ " грн");
        }
        System.out.println(" \uD83D\uDCB0 Підсумкова вартість складу: " + warehouse.getTotalInventoryValue() + " грн");
        System.out.println("==============================================================");
    }

}
