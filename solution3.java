import java.util.*;

class Hotel {
    int HOTEL_ID;
    String HOTEL_NAME;
    String HOTEL_CABFACILITY;
    int HOTEL_RATING;
    int HOTEL_FEES;
    public Hotel(int HOTEL_ID, String HOTEL_NAME, String HOTEL_CABFACILITY, int HOTEL_RATING, int HOTEL_FEES) {
        this.HOTEL_ID = HOTEL_ID;
        this.HOTEL_NAME = HOTEL_NAME;
        this.HOTEL_CABFACILITY = HOTEL_CABFACILITY;
        this.HOTEL_RATING = HOTEL_RATING;
        this.HOTEL_FEES = HOTEL_FEES;
    }
    // Gtters methods
    public int getHOTEL_ID() {
        return HOTEL_ID;
    }
    public String getHOTEL_NAME() {
        return HOTEL_NAME;
    }
    public String getHOTEL_CABFACILITY() {
        return HOTEL_CABFACILITY;
    }
    public int getHOTEL_RATING() {
        return HOTEL_RATING;
    }
    public int getHOTEL_FEES() {
        return HOTEL_FEES;
    }
}

public class solution3 {

    public static int hotelByHighestRating (Hotel arr[],String HOTEL_CABFACILITY) {
        int maxRating = 0;
        for(Hotel h:arr){
            if(h.getHOTEL_RATING() > 5 && h.getHOTEL_CABFACILITY().equalsIgnoreCase(HOTEL_CABFACILITY)){
                maxRating = Math.max(maxRating, h.getHOTEL_RATING());
            }
        }
        return maxRating;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        sc.nextLine();
        Hotel[] hotels = new Hotel[size];
        for (int i = 0; i < size; i++) {
            int HOTEL_ID = sc.nextInt();
            sc.nextLine();
            String HOTEL_NAME = sc.nextLine();
            String HOTEL_CABFACILITY = sc.nextLine();
            int HOTEL_RATING = sc.nextInt();
            sc.nextLine();
            int HOTEL_FEES = sc.nextInt();
            sc.nextLine();
            hotels[i] = new Hotel(HOTEL_ID, HOTEL_NAME, HOTEL_CABFACILITY, HOTEL_RATING, HOTEL_FEES);
        }
        String cabFacility = sc.nextLine();
        int rating  = hotelByHighestRating(hotels, cabFacility);
        if(rating  == 0){
            System.out.println("NO HOTEL WITH GIVEN FACILITY");
        }else if(rating  > 5 && cabFacility.equalsIgnoreCase("YES")){
            System.out.println(rating);
        }

        sc.close();
    }
}