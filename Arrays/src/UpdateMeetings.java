import java.util.*;

public class UpdateMeetings {

    // Merge new meeting into existing schedule
    static int[][] makeNewMeetings(int[][] oldMeetings, int n, int[] newMeeting) {
        List<List<Integer>> updated = new ArrayList<>();
        int start = -1, end = -1;

        // Identify overlapping range
        for (int i = 0; i < n; i++) {
            if (oldMeetings[i][0] <= newMeeting[0] && oldMeetings[i][1] >= newMeeting[0]) {
                start = i;
            }
            if (oldMeetings[i][0] <= newMeeting[1] && oldMeetings[i][1] >= newMeeting[1]) {
                end = i;
            }
        }

        // If no overlap found, insert new meeting directly
        if (start == -1 || end == -1) {
            for (int i = 0; i < n; i++) {
                updated.add(Arrays.asList(oldMeetings[i][0], oldMeetings[i][1]));
            }
            updated.add(Arrays.asList(newMeeting[0], newMeeting[1]));
            updated.sort(Comparator.comparingInt(a -> a.get(0))); // Optional: keep sorted
        } else {
            // Add meetings before merge range
            for (int i = 0; i < start; i++) {
                updated.add(Arrays.asList(oldMeetings[i][0], oldMeetings[i][1]));
            }

            // Merge overlapping meetings
            int mergedStart = oldMeetings[start][0];
            int mergedEnd = oldMeetings[end][1];
            updated.add(Arrays.asList(mergedStart, mergedEnd));

            // Add meetings after merge range
            for (int i = end + 1; i < n; i++) {
                updated.add(Arrays.asList(oldMeetings[i][0], oldMeetings[i][1]));
            }
        }

        return convertListToArray(updated);
    }

    // Convert List<List<Integer>> to int[][]
    static int[][] convertListToArray(List<List<Integer>> list2D) {
        int[][] result = new int[list2D.size()][2];
        for (int i = 0; i < list2D.size(); i++) {
            result[i][0] = list2D.get(i).get(0);
            result[i][1] = list2D.get(i).get(1);
        }
        return result;
    }

    // Print meeting matrix
    static void printMeetings(int[][] meetings) {
        System.out.println("Meetings matrix:");
        for (int[] row : meetings) {
            System.out.println(row[0] + " " + row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of existing meetings: ");
        int size = scanner.nextInt();

        int[][] oldMeetings = new int[size][2];
        System.out.println("Enter start and end times of each meeting:");
        for (int i = 0; i < size; i++) {
            oldMeetings[i][0] = scanner.nextInt();
            oldMeetings[i][1] = scanner.nextInt();
        }

        printMeetings(oldMeetings);

        System.out.print("Enter start and end time of new meeting: ");
        int[] newMeeting = new int[2];
        newMeeting[0] = scanner.nextInt();
        newMeeting[1] = scanner.nextInt();

        int[][] newMeetings = makeNewMeetings(oldMeetings, size, newMeeting);
        printMeetings(newMeetings);

        scanner.close();
    }
}