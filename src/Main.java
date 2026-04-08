import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        String [][] data = {
                {"SP01", "Tivi Samsung", "960", "Electronics"},
                {"SP02", "Phan trang diem Dior", "37", "Trang diem"},
                {"SP03", "Sua tam Bioderma", "75", "Cham soc da"},
                {"SP04", "Nuoc hoa Chanel", "105", "Nuoc hoa"},
                {"SP05", "Tu lanh Panasonic", "720", "Electronics"}
        };

        ArrayList<Product>  list= new ArrayList<>();
        for (int i = 0; i < data.length; i++){
            String id = data[i][0];
            String name = data[i][1];
            double price = Double.parseDouble(data[i][2]);
            String category = data[i][3];
            list.add(new Product(id, name, price, category));
        }

        // 1. Lọc giá sản phẩm > 100
        System.out.println("1.Danh sách sản phẩm lọc theo giá");
        ArrayList<Product> productListByPrice = filterProducts(list, p ->p.getPrice() > 100);

        for (Product p:  productListByPrice){
            System.out.println(p.getId() + " | " +p.getName() + " | "  + p.getPrice() + " | " + p.getCategory());
        }

        // 2. Lọc sp theo category
        System.out.println("\n2.Danh sách sản phẩm lọc theo category");
        ArrayList<Product> productListByCategory = filterProducts(list, p ->p.getCategory().equals("Electronics"));

        for (Product p:  productListByCategory){
            System.out.println(p.getId() + " | " +p.getName() + " | "  + p.getPrice() + " | " + p.getCategory());
        }

    }

    public static ArrayList<Product> filterProducts(ArrayList<Product> list, ProductFilter filter){
        ArrayList<Product> result = new ArrayList<>();
        for (Product p: list){
            if(filter.apply(p)){
                result.add(p);
            }
        }
        return result;
    }
}