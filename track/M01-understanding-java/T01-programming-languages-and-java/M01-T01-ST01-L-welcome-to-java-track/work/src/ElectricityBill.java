public class ElectricityBill {
    public static void main(String[] args) {

        String custoName = "Rahul";
        int units = 350;

        if (units <= 100) {
            int billAmount = 2;
            int totalBill = units * billAmount;
            System.out.print("Cusomer Name" + custoName);
            System.out.println("Totalbill" + totalBill);
        } else if (units <= 200) {
            int billAmount = 3;
            int totalBill = units * billAmount;
            System.out.println("Totalbill" + totalBill);
        } else if (units <= 300) {
            int billAmount = 5;
            int totalBill = units * billAmount;
            System.out.println("Totalbill" + totalBill);
        } else {
            int billAmount = 7;
            int totalBill = units * billAmount;
            System.out.println("Totalbill" + totalBill);
        }
    }

}
