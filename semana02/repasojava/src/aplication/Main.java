package aplication;
import java.util.List;
import java.util.ArrayList;





public class Main {

    final static int CURRENT_YEAR = 2026;
    static list<Integer[]> ageStudentsList = new ArrayList<>();

    public static void main(String[] args) {

        final String GREETING_MESSAGE = "Saludo estudiantes de Java";

        String[] nameStudent = {"Juan", "Maria", "Pedro", "Ana", "Luis"};
        int[] birtYears = {2000, 1998, 2002, 1995, 2001};



        showMessage(GREETTING_MESSAGE);


    }
    static void showMessage(String message) {
        System.out.println(message);

    }
    static int calculateAge(int birtYear) {
        return CURRENT_YEAR - birtYear;

    }
    static list<Integer>fillAgeslist(int[]birthyears) {
        for (int birthyear : birthyears){
            int age = calculateAge(birthyear);

        }




         return agesStudentList;
}

static void listStudents(String[] namesStudentes, List<Integer> agesStudents) {
    System.out.println("Lista de estudiantes:");
    for (int i = 0; i < namesStudentes.length; i++) {
        System.out.print(namesStudentes[i] + " - Edad: " + agesStudents.get(i));
    }
}

}

