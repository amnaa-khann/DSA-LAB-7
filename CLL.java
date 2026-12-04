class Easy5_DaysOfWeek {
    public static void main(String[] args) {
        String[] names = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        // Build the circular linked list
        Day first = new Day();
        first.name = names[0];

        Day last = first;

        for (int i = 1; i < names.length; i++) {
            Day d = new Day();
            d.name = names[i];

            last.next = d;
            last = d;
        }

        last.next = first;

        // Find Friday
        Day today = first;
        int count = 1;

        while (!today.name.equals("Friday")) {
            today = today.next;
            count++;
        }

        System.out.println("Day Present At Node: " + count);
        System.out.println("Today is " + today.name);

        // Move forward 10 days
        Day later = today;

        for (int i = 1; i <= 10; i++) {
            later = later.next;
        }

        System.out.println("After 10 days: " + later.name);

        // Move forward 100 days
        later = today;

        for (int i = 1; i <= 100; i++) {
            later = later.next;
        }

        System.out.println("After 100 days: " + later.name);
    }
}

class Day {
    String name;
    Day next;
}
