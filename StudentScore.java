import java.util.*;

public class StudentScore {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter student records:");
        String input = sc.nextLine();

        StringTokenizer st =
            new StringTokenizer(input, ",;");

        String[] names = new String[100];
        int[] total = new int[100];
        int[] frequency = new int[100];

        int count = 0;

        while(st.hasMoreTokens()) {

            String name = st.nextToken().trim();

            int score = Integer.parseInt(
                st.nextToken().trim()
            );

            System.out.println(name + ": " + score);

            int index = -1;

            // Search for student
            for(int i = 0; i < count; i++) {

                if(names[i].equals(name)) {
                    index = i;
                    break;
                }
            }

            // Existing student
            if(index != -1) {
                total[index] += score;
                frequency[index]++;
            }

            // New student
            else {
                names[count] = name;
                total[count] = score;
                frequency[count] = 1;
                count++;
            }
        }

        System.out.println("Average Scores:");

        for(int i = 0; i < count; i++) {

            double avg =
                (double) total[i] / frequency[i];

            System.out.println(names[i] + ": " + avg);
        }

        sc.close();
    }
}