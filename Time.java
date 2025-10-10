import java.util.Scanner;

public class Time {

    private int hour = 0;
    private int minute = 0;
    private int second = 0;


    public Time(int h, int m, int s) {
        setTime(h, m, s);
    }

   
    public int getHour() {
        return hour;
    }

    public int getMinute() {
        return minute;
    }

    public int getSecond() {
        return second;
    }


    public void setHour(int h) {
        if (h >= 0 && h < 24) {
            hour = h;
        } else {
            System.out.println("Invalid hour. Must be 0-23.");
        }
    }

    public void setMinute(int m) {
        if (m >= 0 && m < 60) {
            minute = m;
        } else {
            System.out.println("Invalid minute. Must be 0-59.");
        }
    }

    public void setSecond(int s) {
        if (s >= 0 && s < 60) {
            second = s;
        } else {
            System.out.println("Invalid second. Must be 0-59.");
        }
    }


    public void setTime(int h, int m, int s) {
        setHour(h);
        setMinute(m);
        setSecond(s);
    }

  
    public void print() {
        System.out.printf("%02d:%02d:%02d%n", hour, minute, second);
    }

  
    public void nextSecond() {
        second++;
        if (second >= 60) {
            second = 0;
            minute++;
            if (minute >= 60) {
                minute = 0;
                hour++;
                if (hour >= 24) {
                    hour = 0;
                }
            }
        }
    }

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hour (0-23): ");
        int h = sc.nextInt();

        System.out.print("Enter minute (0-59): ");
        int m = sc.nextInt();

        System.out.print("Enter second (0-59): ");
        int s = sc.nextInt();

        Time t = new Time(h, m, s);

        System.out.print("Current time: ");
        t.print();

        System.out.println("After adding one second:");
        t.nextSecond();
        t.print();

        sc.close();
    }
}
