import java.util.*;
public class Main {
    static class Event {
        long time;
        int parity;
        Event(long time, int parity) {
            this.time = time;
            this.parity = parity;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int testCases = sc.nextInt();
        while (testCases-- > 0) {
            int eventsCount = sc.nextInt();
            long totalTime = sc.nextLong();
            List<Event> events = new ArrayList<>();
            events.add(new Event(0L, 0)); 
            int i = 0;
            while (i < eventsCount) {
                long time = sc.nextLong();
                int parity = sc.nextInt();
                events.add(new Event(time, parity));
                i++;
            }
            long result = calculate(events, totalTime);
            System.out.println(result);
        }
    }
    static long calculate(List<Event> events, long totalTime) {
        long answer = 0;
        int idx = 0;
        while (idx < events.size() - 1) {
            Event current = events.get(idx);
            Event next = events.get(idx + 1);
            long duration = next.time - current.time;
            int requiredParity = current.parity ^ next.parity;
            long maxContribution = duration;
            if ((duration % 2) != requiredParity) {
                maxContribution--;
            }
            answer += maxContribution;
            idx++;
        }
        long lastTime = events.get(events.size() - 1).time;
        answer += (totalTime - lastTime);
        return answer;
    }
}
