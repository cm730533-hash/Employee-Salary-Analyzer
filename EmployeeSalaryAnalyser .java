import java.util.Scanner;

class Employee {
    int empId;
    String name;
    String department;
    double salary;

    Employee(int empId, String name, String department, double salary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

public class EmployeeSalaryAnalyser {
    static Scanner sc = new Scanner(System.in);
    static Employee[] employees = new Employee[100];
    static int n = 0;
    static long comparisons = 0;

    public static void main(String[] args) {
        // Sample records from the synopsis
        employees[n++] = new Employee(101, "Amit", "HR", 32000);
        employees[n++] = new Employee(102, "Neha", "IT", 58000);
        employees[n++] = new Employee(103, "Rohan", "Finance", 45000);
        employees[n++] = new Employee(104, "Priya", "IT", 72000);

        while (true) {
            System.out.println("\n===== EMPLOYEE SALARY ANALYSER =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Sort by Salary");
            System.out.println("4. Search Employee");
            System.out.println("5. Salary Statistics");
            System.out.println("6. Salary Range Filter");
            System.out.println("7. Compare Algorithms");
            System.out.println("0. Exit");

            switch (readInt("Enter your choice: ")) {
                case 1: addEmployee(); break;
                case 2: display(employees, n); break;
                case 3: sortMenu(); break;
                case 4: searchMenu(); break;
                case 5: statistics(); break;
                case 6: rangeFilter(); break;
                case 7: compareSorts(); break;
                case 0:
                    System.out.println("Thank you!");
                    return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    // ---------- Input helpers ----------
    static String readLine(String msg) {
        System.out.print(msg);
        if (!sc.hasNextLine()) System.exit(0);
        return sc.nextLine().trim();
    }

    static int readInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(readLine(msg));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    static double readSalary(String msg) {
        while (true) {
            try {
                double value = Double.parseDouble(readLine(msg));
                if (value >= 0 && Double.isFinite(value)) return value;
            } catch (NumberFormatException e) {
                // message printed below
            }
            System.out.println("Please enter a valid non-negative number.");
        }
    }

    static String readText(String msg) {
        while (true) {
            String s = readLine(msg);
            if (!s.isEmpty()) return s;
            System.out.println("This field cannot be empty.");
        }
    }

    // ---------- Add and display ----------
    static void addEmployee() {
        if (n == employees.length) {
            System.out.println("Array is full.");
            return;
        }
        int id = readInt("Enter ID: ");
        for (int i = 0; i < n; i++) {
            if (employees[i].empId == id) {
                System.out.println("This ID already exists.");
                return;
            }
        }
        String name = readText("Enter name: ");
        String dept = readText("Enter department: ");
        double salary = readSalary("Enter monthly salary: ");
        employees[n++] = new Employee(id, name, dept, salary);
        System.out.println("Employee added successfully.");
    }

    static void printHeader() {
        System.out.printf("%-8s %-20s %-15s %12s%n", "ID", "Name", "Department", "Salary");
        System.out.println("----------------------------------------------------------");
    }

    static void printRow(Employee e) {
        System.out.printf("%-8d %-20s %-15s %12.2f%n", e.empId, e.name, e.department, e.salary);
    }

    static void display(Employee[] arr, int size) {
        if (size == 0) {
            System.out.println("No records found.");
            return;
        }
        printHeader();
        for (int i = 0; i < size; i++) printRow(arr[i]);
    }

    static Employee[] copyArray() {
        Employee[] copy = new Employee[n];
        for (int i = 0; i < n; i++) copy[i] = employees[i];
        return copy;
    }

    // ---------- Sorting (ascending, by salary) ----------
    static void swap(Employee[] arr, int i, int j) {
        Employee temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    static void bubbleSort(Employee[] arr, int size) {
        for (int i = 0; i < size - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < size - 1 - i; j++) {
                comparisons++;
                if (arr[j].salary > arr[j + 1].salary) {
                    swap(arr, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break; // already sorted: O(n) best case
        }
    }

    static void selectionSort(Employee[] arr, int size) {
        for (int i = 0; i < size - 1; i++) {
            int min = i;
            for (int j = i + 1; j < size; j++) {
                comparisons++;
                if (arr[j].salary < arr[min].salary) min = j;
            }
            swap(arr, i, min);
        }
    }

    static void mergeSort(Employee[] arr, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    static void merge(Employee[] arr, int left, int mid, int right) {
        Employee[] temp = new Employee[right - left + 1];
        int i = left, j = mid + 1, k = 0;
        while (i <= mid && j <= right) {
            comparisons++;
            if (arr[i].salary <= arr[j].salary) temp[k++] = arr[i++];
            else temp[k++] = arr[j++];
        }
        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];
        for (k = 0; k < temp.length; k++) arr[left + k] = temp[k];
    }

    static void sortMenu() {
        if (n == 0) {
            System.out.println("No records to sort.");
            return;
        }
        System.out.println("1. Bubble Sort\n2. Selection Sort\n3. Merge Sort");
        int algo = readInt("Choose algorithm: ");
        if (algo < 1 || algo > 3) {
            System.out.println("Invalid choice.");
            return;
        }
        System.out.println("1. Ascending\n2. Descending");
        int order = readInt("Choose order: ");
        if (order < 1 || order > 2) {
            System.out.println("Invalid choice.");
            return;
        }

        comparisons = 0;
        if (algo == 1) bubbleSort(employees, n);
        else if (algo == 2) selectionSort(employees, n);
        else mergeSort(employees, 0, n - 1);

        if (order == 2) {
            for (int i = 0; i < n / 2; i++) swap(employees, i, n - 1 - i);
        }
        display(employees, n);
        System.out.println("Comparisons made: " + comparisons);
    }

    static void compareSorts() {
        if (n == 0) {
            System.out.println("No records to sort.");
            return;
        }
        System.out.printf("%n%-16s %-12s %-12s %-15s%n", "Algorithm", "Comparisons", "Best", "Average/Worst");

        comparisons = 0;
        bubbleSort(copyArray(), n);
        System.out.printf("%-16s %-12d %-12s %-15s%n", "Bubble Sort", comparisons, "O(n)", "O(n^2)");

        comparisons = 0;
        selectionSort(copyArray(), n);
        System.out.printf("%-16s %-12d %-12s %-15s%n", "Selection Sort", comparisons, "O(n^2)", "O(n^2)");

        comparisons = 0;
        mergeSort(copyArray(), 0, n - 1);
        System.out.printf("%-16s %-12d %-12s %-15s%n", "Merge Sort", comparisons, "O(n log n)", "O(n log n)");

        // Search for the highest salary using both searching algorithms
        Employee[] sorted = copyArray();
        mergeSort(sorted, 0, n - 1);
        double key = sorted[n - 1].salary;

        int linear = 0;
        while (sorted[linear].salary != key) linear++;
        linear++; // index to number of comparisons

        comparisons = 0;
        binarySearch(sorted, n, key);

        System.out.printf("%nSearching for the highest salary (%.2f) in sorted data%n", key);
        System.out.printf("%-16s %-12s %-15s%n", "Algorithm", "Comparisons", "Time Complexity");
        System.out.printf("%-16s %-12d %-15s%n", "Linear Search", linear, "O(n)");
        System.out.printf("%-16s %-12d %-15s%n", "Binary Search", comparisons, "O(log n)");
    }

    // ---------- Searching ----------
    static void searchMenu() {
        if (n == 0) {
            System.out.println("No records to search.");
            return;
        }
        System.out.println("1. By ID (Linear Search)\n2. By Name (Linear Search)\n3. By Salary (Binary Search)");
        int choice = readInt("Choose search type: ");
        comparisons = 0;

        if (choice == 1) {
            int id = readInt("Enter ID: ");
            for (int i = 0; i < n; i++) {
                comparisons++;
                if (employees[i].empId == id) {
                    printHeader();
                    printRow(employees[i]);
                    System.out.println("Comparisons made: " + comparisons);
                    return;
                }
            }
            System.out.println("Employee not found.");
        } else if (choice == 2) {
            String name = readText("Enter name: ");
            boolean found = false;
            for (int i = 0; i < n; i++) {
                comparisons++;
                if (employees[i].name.equalsIgnoreCase(name)) {
                    if (!found) printHeader();
                    printRow(employees[i]);
                    found = true;
                }
            }
            if (!found) System.out.println("Employee not found.");
        } else if (choice == 3) {
            double key = readSalary("Enter salary: ");
            // Binary Search needs sorted data, so sort a copy first
            Employee[] sorted = copyArray();
            mergeSort(sorted, 0, n - 1);
            comparisons = 0; // count only the search
            int index = binarySearch(sorted, n, key);
            if (index == -1) {
                System.out.println("Employee not found.");
            } else {
                // Employees with the same salary sit next to each other
                int start = index, end = index;
                while (start > 0 && sorted[start - 1].salary == key) start--;
                while (end < n - 1 && sorted[end + 1].salary == key) end++;
                printHeader();
                for (int i = start; i <= end; i++) printRow(sorted[i]);
            }
        } else {
            System.out.println("Invalid choice.");
            return;
        }
        System.out.println("Comparisons made: " + comparisons);
    }

    static int binarySearch(Employee[] arr, int size, double key) {
        int low = 0, high = size - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            comparisons++;
            if (arr[mid].salary == key) return mid;
            else if (arr[mid].salary < key) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }

    // ---------- Statistics and filter ----------
    static void statistics() {
        if (n == 0) {
            System.out.println("No records found.");
            return;
        }
        double total = 0;
        Employee highest = employees[0], lowest = employees[0];
        for (int i = 0; i < n; i++) {
            total += employees[i].salary;
            if (employees[i].salary > highest.salary) highest = employees[i];
            if (employees[i].salary < lowest.salary) lowest = employees[i];
        }
        System.out.printf("Total Salary   : %.2f%n", total);
        System.out.printf("Average Salary : %.2f%n", total / n);
        System.out.printf("Highest Salary : %s (%.2f)%n", highest.name, highest.salary);
        System.out.printf("Lowest Salary  : %s (%.2f)%n", lowest.name, lowest.salary);
    }

    static void rangeFilter() {
        double min = readSalary("Enter minimum salary: ");
        double max = readSalary("Enter maximum salary: ");
        if (min > max) {
            System.out.println("Minimum cannot be greater than maximum.");
            return;
        }
        boolean found = false;
        for (int i = 0; i < n; i++) {
            if (employees[i].salary >= min && employees[i].salary <= max) {
                if (!found) printHeader();
                printRow(employees[i]);
                found = true;
            }
        }
        if (!found) System.out.println("No employees in this salary range.");
    }
}
