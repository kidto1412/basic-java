import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.stream.*;

public class BelajarCollection {

    //    List boleh duplicat
    List<String> list = new ArrayList<>();

    {
        list.add("A");
        list.add("B");
        list.add("A");
//        System.out.println(list);
    }

    public List<String> myList() {
        return this.list;
    }

    Set<String> set = new HashSet<>();

    {
        set.add("A");
        set.add("B");
        set.add("A");
    }

    // Map (key-value pair)
    Map<String, Integer> map = new HashMap<>();

    {
        map.put("Andi", 20);
        map.put("Budi", 25);
        map.put("Andi", 22); // overwrite
        System.out.println("Map: " + map);
    }

    // Queue (FIFO)
    Queue<String> queue = new LinkedList<>();

    {
        queue.add("Task1");
        queue.add("Task2");
        System.out.println("Queue: " + queue);
        System.out.println("Poll: " + queue.poll()); // ambil lalu hapus
    }


    public Set<String> getMySet() {
        return this.set;
    }
}
