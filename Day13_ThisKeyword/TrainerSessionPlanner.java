import java.util.Scanner;

class Session {
    String topic;
    String duration;
    String trainer;
    String room;

    Session(String topic, String duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    Session(String topic, String duration) {
        this(topic, duration, "Not Assigned", "Not Assigned");
    }

    Session(String topic) {
        this(topic, "Not Assigned", "Not Assigned", "Not Assigned");
    }

    void display() {
        System.out.println("\nSESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration);
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}

public class TrainerSessionPlanner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Topic: ");
        String topic = sc.nextLine();
        System.out.print("Duration: ");
        String duration = sc.nextLine();
        System.out.print("Trainer: ");
        String trainer = sc.nextLine();
        System.out.print("Room: ");
        String room = sc.nextLine();

        Session fullSession = new Session(topic, duration, trainer, room);
        fullSession.display();

        sc.close();
    }
}
