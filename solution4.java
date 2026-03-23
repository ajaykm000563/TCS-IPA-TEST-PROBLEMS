import java.util.*;

class Student {
   int id;
   String name;
   int totMarksobt;

   Student (int id, String name, int totMarksobt) {
      this.id = id;
      this.name = name;
      this.totMarksobt = totMarksobt;
   }
//    Getters Methods
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getTotMarksobt(){
        return totMarksobt;
    }
}
public class solution4 {
    public static String findStudentWithHighestTotal(Student arr[]){
        String name = "";
        int maxMarks = Integer.MIN_VALUE;
        for(Student student : arr){
            if(student.getTotMarksobt() > maxMarks){
                maxMarks = student.getTotMarksobt();
                name = student.getName();
            }
        }
        return name.toUpperCase();
    }
    public static List<Integer> searchStudentsByPercentage(Student arr[]){
        List<Integer> ids = new ArrayList<>();
        for(Student student : arr){
            double percentage = (student.getTotMarksobt() / 400.0) * 100;
            if(percentage >= 70){
                ids.add(student.getId());
            }
        }
        if(ids.isEmpty()){
            return null;
        }
        Collections.sort(ids);
        return ids;
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        sc.nextLine(); // Consume the newline character
        Student arr[] = new Student[size];
        for(int i = 0; i < size; i++){
            int id = sc.nextInt();
            sc.nextLine(); // Consume the newline character
            String name = sc.nextLine();
            int totMarksobt = sc.nextInt();
            arr[i] = new Student(id, name, totMarksobt);
        }
        String highestTotalStudent = findStudentWithHighestTotal(arr);
        System.out.println(highestTotalStudent);
        List<Integer> ids = searchStudentsByPercentage(arr);
        if (ids != null) {
            for (Integer id : ids) {
                System.out.println(id);
            }
        }else{
            System.out.println("No Student found with mentioned attribute.");
        }

        sc.close();
    }
}