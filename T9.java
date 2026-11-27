public class T9 {
    static void main(String[] args) {
        int[][] timetable = {
                {1, 2, 3},
                {4, 5, 6}
        };

        for (int i = 0; i < timetable.length; i++) {
            for (int j = 0; j < timetable[i].length; j++) {
                System.out.print(timetable[i][j] + " ");
            }
            System.out.println();
        }
    }
}
