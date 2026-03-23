import java.util.*;

class Associate{
    int id;
    String name;
    double scores;
    int experience;  // in months

    public Associate(int id, String name, double scores, int experience) {
        this.id = id;
        this.name = name;
        this.scores = scores;
        this.experience = experience;
    }

    // Getters Methods
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getScores() {
        return scores;
    }

    public int getExperience() {
        return experience;
    }
}

public class Solution2 {

    public static Associate searchAssociateBuyScores(Associate arr[], double score) {

        for(Associate as: arr) {
            if(as.getScores() == score) {
                return as;
            }
        }
        return null;
    }
    public static Associate findAssociateWithMaxExperience(Associate arr[]) {
        int maxexp = Integer.MIN_VALUE;
        Associate maxAssociate = null;

        for(Associate as: arr) {
            if(as.getExperience() > maxexp) {
                maxexp = as.getExperience();
                maxAssociate = as;
            }
        }
        return maxAssociate;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        sc.nextLine(); // Consume newline
        Associate arr[] = new Associate[size];

        for(int i=0; i<size; i++) {
            int id = sc.nextInt();
            sc.nextLine(); // Consume newline
            String name = sc.nextLine();
            double scores = sc.nextDouble();
            sc.nextLine(); // Consume newline
            int experience = sc.nextInt();
            sc.nextLine(); // Consume newline
            arr[i] = new Associate(id, name, scores, experience);
        }

        double scoreToSearch = sc.nextDouble();

        Associate result1 = searchAssociateBuyScores(arr, scoreToSearch);
        if(result1 != null) {
            System.out.println(result1.getId());
            System.out.println(result1.getName());
        } else {
            System.out.println("No Associate found with mentioned scores");
        }

        Associate result2 = findAssociateWithMaxExperience(arr);
        if(result2 != null) {
            System.out.println(result2.getId());
        } else {
            System.out.println("No associates found.");
        }

        sc.close();
    }
}
