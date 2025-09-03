import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        basicJava();
        Person person = new Person();
        person.name = "Dimas";
        person.age = 20;
        person.sayHello();

        Bank bank = new Bank();
        bank.deposit(26);
        System.out.println(bank.getBalance());

        Animal animal = new Dog("Angel");
        animal.setName("Pepek");
        animal.sound();

        Shape s = new Circle();
        s.draw();

        Flyable f = new Bird();
        f.fly();

        BelajarCollection c = new BelajarCollection();
        c.myList();
        c.getMySet();


        //    Stream
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> even = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(even);

        // Mapping (ubah angka jadi string)
        List<String> stringList = numbers.stream()
                .map(n -> "Angka: " + n)
                .collect(Collectors.toList());
        System.out.println(stringList);

        // Reduce (jumlahkan semua angka)
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan nama: ");
        String nama = sc.nextLine();
        System.out.println("Halo, " + nama);

        try {
            int hasil = 10 / 0; // Error
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Program tetap jalan.");
        }
    }

    public static void basicJava() {
        //        variable
        int a = 10;
        double b = 2.5;
        boolean ok = a > b;
        char letter = 'A';
        System.out.println("a + b = " + (a + b) + ", ok? " + ok);

//        Operator
        // Aritmatika
        System.out.println("Tambah: " + (a + b));
        System.out.println("Kurang: " + (a - b));
        System.out.println("Kali: " + (a * b));
        System.out.println("Bagi: " + (a / b));
        System.out.println("Modulo: " + (a % b));
// Perbandingan
        System.out.println("Apakah a > b? " + (a > b));
// Logika
        boolean x = true, y = false;
        System.out.println("AND: " + (x && y));
        System.out.println("OR: " + (x || y));

//        control flow
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
        int j = 0;
        while (j < 5) {
            System.out.println(j++);
        }

//        array
        int[] angka = {10, 20, 30, 40};
        for (int i = 0; i < angka.length; i++) {
            System.out.println("aray Index " + i + " = " + angka[i]);
        }

        int nilai = 90;
        if (nilai >= 90) {
            System.out.println("A");
        } else if (nilai >= 75) {
            System.out.println("B");
        } else {
            System.out.println("C");
        }

        String role = "Admin";
        switch (role) {
            case "admin":
                System.out.println("Anda admin!");
                break;
            case "user":
                System.out.println("Anda user!");
                break;
        }
    }
}

