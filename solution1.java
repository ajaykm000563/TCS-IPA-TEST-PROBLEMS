import java.util.*;
class Phone {
    int phoneId;
    String os;
    String brand;
    int price;
    public Phone(int phoneId, String os, String brand, int price) {
        this.phoneId = phoneId;
        this.os = os;
        this.brand = brand;
        this.price = price;
    }
    public int getPhoneId() {
        return phoneId;
    }
    public String getOs(){
        return os;
    }
    public String getBrand() {
        return brand;
    }
    public int getPrice() {
        return price;
    }
}


public class solution1 {

    public static int findPriceForGivenBrand(Phone arr[],String brand) {
        int sum = 0;
        for(Phone phone:arr){
            if(phone.getBrand().equals(brand)){
                sum += phone.getPrice();
            }
        }

        return sum;
    }

    public static Phone getPhoneIdBasedOnOs(Phone arr[], String os) {
        for(Phone phone:arr){
            if(phone.getOs().equalsIgnoreCase(os) && phone.getPrice() >= 50000){
                return phone;
            }
        }
        return null;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Phone arr[] = new Phone[4];
        for(int i=0; i<4; i++){
            int phoneId = sc.nextInt();
            sc.nextLine();
            String os = sc.nextLine();
            String brand = sc.nextLine();
            int price = sc.nextInt();
            sc.nextLine();
            arr[i] = new Phone(phoneId, os, brand, price);
        }
        String brand = sc.nextLine();
        String os = sc.nextLine();
        int sum = findPriceForGivenBrand(arr, brand);
        if(sum > 0){
            System.out.println(sum);
        } else {
            System.out.println("The given Brand is not available");
        }
        Phone phone = getPhoneIdBasedOnOs(arr, os);
        if(phone != null){
            System.out.println(phone.getPhoneId());
        } else {
            System.out.println("No phone is available with the specified os and price range");
        }
    }
}