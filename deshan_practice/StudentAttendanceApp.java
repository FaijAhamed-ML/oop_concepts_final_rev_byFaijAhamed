package deshan_practice;
import java.util.Scanner;
public class StudentAttendanceApp {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        try{
            System.out.print("Enter total lectures :");
            int totalLectures = sc.nextInt();
            System.out.print("Enter attended lectures :");
            int attendedLectures = sc.nextInt();
            if ((totalLectures*3/4) > attendedLectures) {
                throw new LowAttendanceException();
            } else if (totalLectures<=0) {
                throw new InvalidLectureCountException();
            }else  {
                double attendedLecturesPercent = (double) attendedLectures/totalLectures *100;
                System.out.println("\nAttendance Percentage : "+attendedLecturesPercent+"%");
                System.out.println("\nAttendance requirement satisfied.");
            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
