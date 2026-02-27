package demo_sap_xep;

import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Product implements Comparable<Product>{
    private int id;
    private String name;
    private Date expireDate;
    private double price;

    public Product() {
    }

    public Product(int id, String name, Date expireDate, double price) {
        this.id = id;
        this.name = name;
        this.expireDate = expireDate;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(Date expireDate) {
        this.expireDate = expireDate;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        NumberFormat nf = NumberFormat.getNumberInstance();
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", expireDate=" + sdf.format(expireDate) +
                ", price=" + nf.format(price) +
                '}';
    }

    @Override
    public int compareTo(Product o) {
        return id-o.id; //Sap xep id tang dan
    }
}
