package co.istad.jdbc;

import co.istad.jdbc.config.DbConfig;
import co.istad.jdbc.model.Product;
import co.istad.jdbc.service.ProductService;
import co.istad.jdbc.service.ProductServiceImpl;
import co.istad.jdbc.util.InputUtil;
import co.istad.jdbc.util.ViewUtil;

import java.math.BigDecimal;
import java.util.List;

public class JdbcProgram {
    public static void main(String[] args) {

        // Init connection
        DbConfig.init();
        // Init service object
        ProductService productService = new ProductServiceImpl();

        do {
            ViewUtil.printMenu();
            int option = InputUtil.getInteger("Enter menu: ");
            switch (option) {
                case 0 -> System.exit(0);
                case 1 -> {
                    try{
                        List<Product> productList = productService.findAll();
                        ViewUtil.printProductList(productList);
                    }catch (RuntimeException e){
                        ViewUtil.printHeader(e.getMessage());
                    }
                }
                case 2 -> System.out.println("Search");
                case 3 -> {
                    String code = InputUtil.getText("Enter code: ");
                    String name = InputUtil.getText("Enter name: ");
                    BigDecimal price = InputUtil.getMoney("Enter price: ");
                    Integer qty = InputUtil.getInteger("Enter qty: ");

                    Product product = new Product(code, name, price, qty, true);
                    try{
                        productService.save(product);
                        ViewUtil.printHeader("Product saved successfully");
                    }catch (RuntimeException e){
                        ViewUtil.printHeader(e.getMessage());
                    }
                }
                case 5 -> {
                    try {
                        // 1. Get ID from user
                        Integer idToDelete = InputUtil.getInteger("Enter Product ID to delete: ");

                        // 2. Call service to delete
                        productService.deleteById(idToDelete);

                        // 3. Show success
                        ViewUtil.printHeader("Product deleted successfully!");
                    } catch (RuntimeException e) {
                        // Show error if ID doesn't exist or SQL fails
                        ViewUtil.printHeader(e.getMessage());
                    }
                }
                default -> System.out.println("Invalid menu..!");
            }
        }while (true);
    }
}


