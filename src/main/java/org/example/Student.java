package org.example;
import java.io.Serializable;
import java.io.*;
import java.util.ArrayList;


public class Student implements Serializable {
    private String name;
    private int age;
    private String gender;

    //обычный
    public Student() {

    }

    //с параметрами
    public Student(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }

    //билдер
    public static class Builder {
        private String name;
        private int age;
        private String gender;

        public Builder setName(String name) {
            this.name = name;
            return this;
        }

        public Builder setAge(int age) {
            this.age = age;
            return this;
        }

        public Builder setGender(String gender) {
            this.gender = gender;
            return this;
        }

        public Student build() {
            // Билдер в конце вызывает конструктор с параметрами
            return new Student(name, age, gender);
        }
    }

    // Геттер для фильтрации и toString для вывода
    public String getGender() { return gender; }

    @Override
    public String toString() {
        return "Студент: " + name + ", Возраст: " + age + ", Пол: " + gender;
    }

    //программа
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();

        // Добавляем студентов разными способами:
        students.add(new Student("Иван", 20, "мужской"));
        students.add(new Student("Ильшат", 39, "мужской"));
        students.add(new Student("Анна", 23, "женский"));

        // Использование Билдера:
        Student st2 = new Student.Builder()
                .setName("Мария")
                .setAge(19)
                .setGender("женский")
                .build();
        students.add(st2);

        String file = "students.dat";

        // Запись списка в файл
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(students);
            System.out.println("Данные успешно записаны в файл.\n");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Чтение из файла и фильтрация
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            ArrayList<Student> listFromFile = (ArrayList<Student>) ois.readObject();

            System.out.println("Студенты мужского пола из файла:");
            for (Student s : listFromFile) {
             //   if ("мужской".equalsIgnoreCase(Student.getGender())) {
                if (s.getGender().equals("мужской")) {
                    System.out.println(s);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}