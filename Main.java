public class Main {

    // Clase que representa a un estudiante
    static class Student {
        int age;
        int semester;
        int socioEconomicStratum;
        int coursesCompleted;
        int coursesPending;
        String program;
        int programId;

        // Constructor para inicializar los datos
        public Student(int age, int semester, int socioEconomicStratum,
                       int coursesCompleted, int coursesPending,
                       String program, int programId) {
            this.age = age;
            this.semester = semester;
            this.socioEconomicStratum = socioEconomicStratum;
            this.coursesCompleted = coursesCompleted;
            this.coursesPending = coursesPending;
            this.program = program;
            this.programId = programId;
        }

        // Método para mostrar la información de un estudiante
        public void printInfo() {
            System.out.println("Program: " + program +
                    " | ProgramId: " + programId +
                    " | Age: " + age +
                    " | Semester: " + semester +
                    " | Stratum: " + socioEconomicStratum +
                    " | Courses Completed: " + coursesCompleted +
                    " | Courses Pending: " + coursesPending);
        }
    }

    // Clase para algoritmos de ordenamiento
    static class Sorting {

        // Ordena por edad de menor a mayor usando Bubble Sort
        public static void bubbleSortByAge(Student[] students) {
            int n = students.length;
            for (int i = 0; i < n - 1; i++) {
                for (int j = 0; j < n - i - 1; j++) {
                    if (students[j].age > students[j + 1].age) {
                        Student temp = students[j];
                        students[j] = students[j + 1];
                        students[j + 1] = temp;
                    }
                }
            }
        }

        // Ordena por semestre de mayor a menor usando Selection Sort
        public static void selectionSortBySemester(Student[] students) {
            int n = students.length;
            for (int i = 0; i < n - 1; i++) {
                int maxIndex = i;
                for (int j = i + 1; j < n; j++) {
                    if (students[j].semester > students[maxIndex].semester) {
                        maxIndex = j;
                    }
                }
                Student temp = students[maxIndex];
                students[maxIndex] = students[i];
                students[i] = temp;
            }
        }
    }

    // Clase para algoritmos de búsqueda
    static class Searching {

        // Busca un estudiante por ProgramId con búsqueda lineal
        public static Student linearSearchByProgramId(Student[] students, int programId) {
            for (Student s : students) {
                if (s.programId == programId) {
                    return s;
                }
            }
            return null;
        }

        // Busca un estudiante por edad con búsqueda binaria
        // Nota: el arreglo debe estar ordenado previamente por edad
        public static Student binarySearchByAge(Student[] students, int age) {
            int left = 0;
            int right = students.length - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;

                if (students[mid].age == age) {
                    return students[mid];
                } else if (students[mid].age < age) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return null;
        }
    }

    // Método principal donde se hacen las pruebas
    public static void main(String[] args) {
        // Se crean 10 estudiantes de prueba
        Student[] students = {
                new Student(20, 2, 3, 8, 2, "Computer Science", 101),
                new Student(22, 5, 2, 20, 5, "Mathematics", 102),
                new Student(19, 1, 4, 5, 8, "Law", 103),
                new Student(25, 9, 1, 35, 2, "Engineering", 104),
                new Student(21, 3, 5, 12, 3, "Medicine", 105),
                new Student(23, 7, 6, 28, 1, "Architecture", 106),
                new Student(18, 1, 2, 4, 9, "Psychology", 107),
                new Student(24, 8, 3, 32, 2, "Economics", 108),
                new Student(20, 4, 1, 16, 6, "Philosophy", 109),
                new Student(26, 10, 4, 40, 0, "Business", 110)
        };

        System.out.println("=== Original List of Students ===");
        for (Student s : students) {
            s.printInfo();
        }

        // Ordenamiento por edad (Bubble Sort)
        Sorting.bubbleSortByAge(students);
        System.out.println("\n=== After Bubble Sort by Age (Ascending) ===");
        for (Student s : students) {
            s.printInfo();
        }

        // Ordenamiento por semestre (Selection Sort)
        Sorting.selectionSortBySemester(students);
        System.out.println("\n=== After Selection Sort by Semester (Descending) ===");
        for (Student s : students) {
            s.printInfo();
        }

        // Búsqueda lineal por programId
        int searchProgramId = 106;
        Student foundByProgramId = Searching.linearSearchByProgramId(students, searchProgramId);
        System.out.println("\n=== Linear Search by ProgramId (" + searchProgramId + ") ===");
        if (foundByProgramId != null) {
            foundByProgramId.printInfo();
        } else {
            System.out.println("Student not found.");
        }

        // Búsqueda binaria por edad
        // Primero se ordena de nuevo por edad
        Sorting.bubbleSortByAge(students);
        int searchAge = 21;
        Student foundByAge = Searching.binarySearchByAge(students, searchAge);
        System.out.println("\n=== Binary Search by Age (" + searchAge + ") ===");
        if (foundByAge != null) {
            foundByAge.printInfo();
        } else {
            System.out.println("Student not found.");
        }
    }
}
