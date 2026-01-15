package app;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Set<Integer> total = new HashSet<>();

        System.out.println("Quantos alunos para o curso A:");
        int qtda = sc.nextInt();

        for (int i = 0; i < qtda; i++) {
            System.out.println("Digite o id " + (i + 1));
            int id = sc.nextInt();
            total.add(id);

        }

        System.out.println("Quantos alunos para o curso B:");
        int qtdb = sc.nextInt();

        for (int i = 0; i < qtdb; i++) {
            System.out.println("Digite o id " + (i + 1));
            int id = sc.nextInt();
            total.add(id);
        }

        System.out.println("Quantos alunos para o curso C: ");
        int qtdc = sc.nextInt();

        for (int i = 0; i < qtdc; i++) {
            System.out.println("Digite o id " + (i + 1));
            int id = sc.nextInt();
            total.add(id);
        }

        System.out.println("Total de alunos: " + total.size());

        sc.close();
        ;
    }
}
