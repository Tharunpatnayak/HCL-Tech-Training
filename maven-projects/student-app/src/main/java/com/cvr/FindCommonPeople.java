package com.cvr;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
class Participant {
    int id;
    String name;
    String event;

    public Participant(int id, String name, String event) {
        this.id = id;
        this.name = name;
        this.event = event;
    }
}
public class FindCommonPeople {

    public static void main(String[] args) {

        List<Participant> event1 = new ArrayList<>();
        List<Participant> event2 = new ArrayList<>();
        event1.add(new Participant(1, "Rahul", "Java"));
        event1.add(new Participant(2, "jeevan", "Java"));
        event1.add(new Participant(3, "Arun", "Java"));
        event1.add(new Participant(4, "suman", "Java"));
        event2.add(new Participant(2, "jeevan", "Python"));
        event2.add(new Participant(3, "Arun", "Python"));
        event2.add(new Participant(5, "Kiran", "Python"));
        Set<Integer> ids = new HashSet<>();
        for (Participant p : event1) {
            ids.add(p.id);
        }
        System.out.println("Common Participants:");
        for (Participant p : event2) {
            if (ids.contains(p.id)) {
                System.out.println(
                    p.id + " " + p.name
                );
            }
        }
    }
}