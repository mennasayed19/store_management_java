import java.util.Scanner;
// Initialize data (declared here in main, passed into methods as parameters)
String[] names = {"Ahmed Hassan", "Layla Mohamed", "Omar Ali",
        "Fatima Khaled", "Youssef Ibrahim"};
        double[] grades = {85.5, 92.0, 58.5, 76.0, 88.5};
        int studentCount = 5;
void main() {


    Scanner scanner = new Scanner(System.in);
    int choice;

    do {

        DisplayStudentMenue();
        choice = scanner.nextInt();
        scanner.nextLine(); // clear the buffer

        switch (choice) {
            case 1 -> {
                System.out.println("Is 85.5 valid? " +  isValidGrade(85.5) );
                System.out.println("Is 150 valid? "  + isValidGrade(150) );
                System.out.println("Is 'Ahmed Hassan' valid? " +  isValidName("Ahmed Hassan") );
                System.out.println("Is '' valid? "  + isValidName(""));
                System.out.println("Is 75 passing? " +   isPassingGrade(75.0) );
            }
            case 2 -> {
                double average =  calculateAverage(grades, studentCount) ;
                System.out.printf("Class Average: %.2f%n", average);
            }
            case 3 -> {
                System.out.print("Enter student index (0-4): ");
                int index = scanner.nextInt();
                if (index >= 0 && index < studentCount) {
                    char letter = getLetterGrade(index);
                    System.out.println(names[index] + " has letter grade: " + letter);
                } else System.out.println("Invalid index!");
            }
            case 4 -> {
                System.out.print("Exam 1: "); double e1 = scanner.nextDouble();
                System.out.print("Exam 2: "); double e2 = scanner.nextDouble();
                System.out.print("Final:  "); double fin = scanner.nextDouble();
                double weighted =  calculateWeightedAverage(e1, e2, fin);
                System.out.printf("Weighted Average: %.2f%n", weighted);
            }
            case 5 -> System.out.println("Passing: Students count is " +  countPassingStudents());
            case 6 -> {
                System.out.print("Name to format: ");
                String raw = scanner.nextLine();
                System.out.println("Formatted: " + formatStudentName(raw));
            }
            case 7 -> {
                System.out.print("Enter student index (0-4): ");
                int p = scanner.nextInt();
                if (p >= 0 && p < studentCount)
                    System.out.println(names[p] + " - " +  getPerformanceLevel (p));
            }
            case 8 -> {
                System.out.print("Name to search: ");
                String q = scanner.nextLine();
                int found =  findStudentByName(q);
                if (found != -1) System.out.println("Found at index " + found + ": " + names[found]);
                else System.out.println("Student not found!");
            }
            case 9 -> {
                int top =  findTopStudent() ;
                System.out.println("Top: " + names[top] + " (" + grades[top] + ")");
            }
            case 10 -> {
                System.out.printf("Highest: %.2f%n",  findHighestGrade());
                System.out.printf("Lowest:  %.2f%n",  findLowestGrade() );
            }
            case 11 -> {
                String[] failing =  getFailingStudents();
                if (failing.length == 0) System.out.println("No failing students!");
                else for (String s : failing) System.out.println("- " + s);
            }
            case 12 -> {
                System.out.print("Enter student index (0-4): ");
                int s = scanner.nextInt();
                if (s >= 0 && s < studentCount) displayStudentRecord (s);
                else System.out.println("Invalid index!");
            }
//            case 13 -> /* Call displayClassReport(names, grades, studentCount) */;
//            case 14 -> /* Call displayTopPerformers(...) to show the top 3 */;
            case 0  -> System.out.println("Exiting... Thank you!");
            default -> System.out.println("Invalid choice! Try again.");
        }
    } while (choice != 0);

    scanner.close();
}

 void DisplayStudentMenue(){
     System.out.println("\n========================================");
     System.out.println("    STUDENT GRADE PROCESSOR MENU");
     System.out.println("========================================");
     System.out.println("1.  Test Validation Functions");
     System.out.println("2.  Calculate Class Average");
     System.out.println("3.  Get Letter Grade for a Student");
     System.out.println("4.  Calculate Weighted Average");
     System.out.println("5.  Count Passing Students");
     System.out.println("6.  Format a Student Name");
     System.out.println("7.  Get Performance Level");
     System.out.println("8.  Find Student by Name");
     System.out.println("9.  Find Top Student");
     System.out.println("10. Find Highest and Lowest Grades");
     System.out.println("11. Get Failing Students List");
     System.out.println("12. Display Single Student Record");
     System.out.println("13. Display Full Class Report");
     System.out.println("14. Display Top 3 Performers");
     System.out.println("0.  Exit");
     System.out.print("Enter your choice: ");
 }
  boolean isValidGrade(double grade) {
            return grade >= 0 && grade <= 100;
        }
 boolean isValidName(String name) {
            return name != null &&
                    !name.trim().isEmpty() &&
                    name.matches("[a-zA-Z ]+");
        }

        String formatStudentName(String name) {

            if (!isValidName(name)) {
                return "Invalid Name";
            }

            name = name.trim().toLowerCase();

            String result = "";
            boolean newWord = true;

            for (int i = 0; i < name.length(); i++) {

                char ch = name.charAt(i);

                if (ch == ' ') {
                    result += ch;
                    newWord = true;
                }
                else if (newWord) {
                    result += (char)(ch - 32);
                    newWord = false;
                }
                else {
                    result += ch;
                }
            }

            return result;
        }
         boolean isPassingGrade(double grade) {
            return grade >= 60;
        }
 double calculateAverage(double[] grades, int count) {
            double sum = 0;
            for (int i = 0; i < count; i++) {
                sum += grades[i];
            }
            return sum / count;
        }
        char getLetterGrade(int index) {
            if (grades[index] >= 90&&grades[index]<=100) return 'A';
            else if (grades[index] >= 80&&grades[index]<=89) return 'B';
            else if (grades[index] >= 70&&grades[index]<79) return 'C';
            else if (grades[index] >= 60&&grades[index]<=69) return 'D';
            else return 'F';
        }

        double calculateWeightedAverage(
                double exam1, double exam2, double finalExam
        ) {

            return (exam1 * 0.30) +
                    (exam2 * 0.30) +
                    (finalExam * 0.40);
        }

        int countPassingStudents() {

            int passing = 0;

            for (int i = 0; i < grades.length; i++) {

                if (isPassingGrade(grades[i])) {
                    passing++;
                }
            }

            return passing;
        }
        String getPerformanceLevel(int index) {

            if (grades[index] >= 90&&grades[index]<=100) return "Excellent";
            else if (grades[index] >= 80&&grades[index]<=89) return "Good";
            else if (grades[index] >= 70&&grades[index]<79) return "Satisfactory";
            else if (grades[index] >= 60&&grades[index]<=69) return "Needs Improvement";
            else return "Failing";
        }
        int findStudentByName(String name){
        for(int i=0;i<studentCount;i++){
            if(names[i].equalsIgnoreCase(name.trim())) return i;

        }
    return -1;
        }
        int findTopStudent() {
           int top=0;
            for (int i=1;i<studentCount;i++) {
                if (grades[i] > grades[top]) {
                    top = i;
                }
            }
            return top;
        }
        double findHighestGrade() {

            double highest = grades[0];

            for (int i = 1; i < grades.length; i++) {

                if (grades[i] > highest) {
                    highest = grades[i];
                }
            }

            return highest;
        }

         double findLowestGrade() {

            double lowest = grades[0];

            for (int i = 1; i < studentCount; i++) {

                if (grades[i] < lowest) {
                    lowest = grades[i];
                }
            }

            return lowest;
        }

        String [] getFailingStudents(){
   int  failingCount=0;
         for(int i=0;i<studentCount;i++ ){
             if(!isPassingGrade(grades[i])){
                 failingCount++;
             }
         }
            String[] failing = new String[failingCount];

            int index = 0;

            for (int i = 0; i < studentCount; i++) {

                if (!isPassingGrade(grades[i])) {
                    failing[index] = names[i];
                    index++;
                }
            }

            return failing;

}
           void displayStudentRecord(int index) {

            System.out.println("\n===== Student Record =====");

            System.out.println("Name: " + names[index]);
            System.out.println("Grade: " + grades[index]);
            System.out.println("Letter: " +
                   getLetterGrade(index));
//
          System.out.println("Performance: " +
                   getPerformanceLevel(index));
        }

        void displayClassReport() {
            System.out.println("\n==================== CLASS REPORT ====================");

            System.out.printf("%-25s %-15s %-10s%n", "Student Name", "Grade", "Letter");
            System.out.println("======================================================");

            for (int i = 0; i < studentCount; i++) {
                System.out.printf("%-25s %-15.2f %-10s%n", names[i], grades[i], getLetterGrade(i));
            }

            System.out.println("======================================================");
        }
