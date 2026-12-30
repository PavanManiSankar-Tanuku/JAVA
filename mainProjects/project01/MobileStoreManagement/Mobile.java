package mainProjects.project01.MobileStoreManagement;

public class Mobile {

    private int mobileId;
    private String brand;
    private String model;
    private int price;
    private byte ram;
    private static final String storeName;
    private static int totalMobiles;
    private static int nextMobileId;

//    I found static block and variables inside the static block won't be private.
//    Defining the static variable's inside the static block make them local variable's.
    static {
        storeName = "Pavan Mani Sankar Store";
        totalMobiles = 0;
        nextMobileId = 1001;
    }

    public Mobile(String brand, String model, int price, byte ram) {
//      For consistency, we are assigning the mobile ID using 'this'.
        this.mobileId = nextMobileId++;
        this.brand = brand;
        this.model = model;
        this.price = price;
        this.ram = ram;

        totalMobiles++;
    }

    public Mobile(String brand, String model, byte ram) {
//        For consistency, we are assigning the mobile ID using 'this'.
        this.mobileId = nextMobileId++;
        this.brand = brand;
        this.model = model;
        this.ram = ram;

        totalMobiles++;
    }

    //    you are prohibited to setting new mobile ID
    public int getMobileId() {
        return mobileId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public byte getRam() {
        return ram;
    }

    public void setRam(byte ram) {
        this.ram = ram;
    }

    //  setting(modifying) the 'totalMobiles' and 'storeName' is prohibited.
    public static String getStoreName() {
        return storeName;
    }

    public static int getTotalMobiles() {
        return totalMobiles;
    }

    //    show details method
    public void showDetails() {
        System.out.println("Mobile ID: " + mobileId);
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Price: " + price);
        System.out.println("Ram: " + ram + " GB");
    }
}
