package employee_filtering.java_dev;

import java.util.*;

public class EmployeeFilteringFinal {
    private static final String KEY_AGE = "Возраст";
    private static final String KEY_SALARY = "Зарплата";
    private static final String KEY_NAME = "Имя";

    public static void main(String[] args) {
        List<Map<String, String>> employees = getListOfEmployees();

        System.out.println("=== МОЛОДЫЕ ===");
        List<Integer> youth = getPositionsOfYoungEmp(employees);
        printYoungEmp(youth, employees);


        System.out.println("=== РУБЛИ ===");
        List<Integer> empWithSalaryInRub = getPositionsOfEmpWithSalaryInRub(employees);
        printYoungEmp(empWithSalaryInRub, employees);

        System.out.println("=== СРЕДНИЙ ВОЗРАСТ ===");
        System.out.println(middleAgeOfEmps(employees).orElseThrow());
    }

    public static List<Map<String, String>> getListOfEmployees() {
        String v = null;
        Map<String, String> employee1 = new HashMap<>();
        employee1.put("Имя", "Максим");
        employee1.put("Возраст", "32");
        employee1.put("Должность", "Middle java dev");
        employee1.put("Зарплата", " $ 1200");

        Map<String, String> employee2 = new HashMap<>();
        employee2.put("Имя", "Иван");
        employee2.put("Возраст", "25");
        employee2.put("Должность", "Junior Java dev");
        employee2.put("Зарплата", "50000 ₽");

        Map<String, String> employee3 = new HashMap<>();
        employee3.put("Имя", "Мария");
        employee3.put("Возраст", "35");
        employee3.put("Должность", "Senior Java automation QA");
        employee3.put("Зарплата", "160000 ₽");

        Map<String, String> employee4 = new HashMap<>();
        employee4.put("Имя", "Петр");
        employee4.put("Возраст", "28");
        employee4.put("Должность", "Dev-ops");
        employee4.put("Зарплата", "1700$");

        Map<String, String> employee5 = new HashMap<>();
        employee5.put("Имя", "Анна");
        employee5.put("Возраст", "31");
        employee5.put("Должность", "Middle functional tester");
        employee5.put("Зарплата", "€ 1100");

        Map<String, String> employee6 = new HashMap<>();
        employee6.put("Имя", "Кирилл");
        employee6.put("Возраст", "36");
        employee6.put("Должность", "Senior Java dev");
        employee6.put("Зарплата", "€ 2500");

        Map<String, String> employee7 = new HashMap<>();
        employee7.put("Имя", "Дмитрий");
        employee7.put("Возраст", "22");
        employee7.put("Должность", "Junior java automation Q");
        employee7.put("Зарплата", "45000 ₽");

        return List.of(
                employee1,
                employee2,
                employee3,
                employee4,
                employee5,
                employee6,
                employee7);
    }

    public static List<Integer> getPositionsOfYoungEmp(List<Map<String, String>> employees) {
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < employees.size(); i++) {
            String valueOfAge = employees.get(i).get(KEY_AGE);
            if (valueOfAge != null && !valueOfAge.isBlank()) {
                try {
                    int integerValueOfAge = Integer.parseInt(valueOfAge.trim());
                    if (integerValueOfAge < 30) {
                        numbers.add(i);
                    }
                } catch (NumberFormatException e) {
                    System.err.println("Пропущен некорректный возраст у сотрудника №" + i + ": '" + valueOfAge + "'");
                }
            }
        }

        return numbers;
    }

    public static List<Integer> getPositionsOfEmpWithSalaryInRub(List<Map<String, String>> employees) {
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < employees.size(); i++) {
            String salary = employees.get(i).get(KEY_SALARY);

            if (salary != null && !salary.isBlank()) {
                String lowerSalary = salary.toLowerCase().trim();
                if (lowerSalary.contains("₽") && !lowerSalary.contains("$") && !lowerSalary.contains("€")) {
                    numbers.add(i);
                }
            }
        }

        return numbers;
    }

    public static Optional<Double> middleAgeOfEmps(List<Map<String, String>> employees) {
        double totalAge = 0;
        int validCount = 0;

        for (int i = 0; i < employees.size(); i++) {
            String valueOfAge = employees.get(i).get(KEY_AGE);

            if (valueOfAge != null && !valueOfAge.isBlank()) {
                try {
                    int integerValueOfAge = Integer.parseInt(valueOfAge.trim());
                    totalAge += integerValueOfAge;
                    validCount++;
                } catch (NumberFormatException e) {
                    System.err.println("Пропущен некорректный возраст у сотрудника №" + i + ": '" + valueOfAge + "'");
                }
            }
        }

        return validCount > 0 ? Optional.of(totalAge / validCount) : Optional.empty();
    }

    public static void printYoungEmp(List<Integer> numbers, List<Map<String, String>> employees) {
        for (int number : numbers) {
            System.out.println(getEmployeeName(employees.get(number)));
        }
    }

    private static String getEmployeeName(Map<String, String> employee) {
        return employee.getOrDefault(KEY_NAME, "Неизвестно");
    }
}
