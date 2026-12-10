import java.io.*;
import java.util.*;
// Custom Exception for invalid age
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}
// Custom Exception for invalid patient details
class InvalidPatientDataException extends Exception {
    public InvalidPatientDataException(String message) {
        super(message);
    }
}
class Patient {
    private String patientId;
    private String name;
    private int age;
    private String disease;

    public Patient(String patientId, String name, int age, String disease) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
    }

    public String toCsvLine() {
        return patientId + "," + name + "," + age + "," + disease;
    }

    public static Patient fromCsvLine(String line) {
        String[] parts = line.split(",");
        if (parts.length == 4) {
            try {
                int parsedAge = Integer.parseInt(parts[2].trim());
                return new Patient(parts[0].trim(), parts[1].trim(), parsedAge, parts[3].trim());
            } catch (NumberFormatException e) {
                return null; // Skip corrupted record
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-18s | %-5d | %-20s", patientId, name, age, disease);
    }
}
public class ASS5 {
    static final String FILE_PATH = "patients_data.txt";

    static void validatePatient(String id, String name, int age, String disease)
            throws InvalidAgeException, InvalidPatientDataException {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidPatientDataException("Patient ID cannot be empty.");
        }
        if (name == null || name.trim().length() < 2) {
            throw new InvalidPatientDataException("Name must have at least 2 characters.");
        }
        if (age <= 0 || age > 130) {
            throw new InvalidAgeException("Invalid Age: " + age + ". Must be between 1 and 130.");
        }
        if (disease == null || disease.trim().isEmpty()) {
            throw new InvalidPatientDataException("Diagnosis/Disease cannot be empty.");
        }
        if (id.contains(",") || name.contains(",") || disease.contains(",")) {
            throw new InvalidPatientDataException("Fields cannot contain commas (',').");
        }
    }
    static void addPatient(String id, String name, String ageInput, String disease) {
        try {
            int age;
            try {
                age = Integer.parseInt(ageInput.trim());
            } catch (NumberFormatException e) {
                throw new InvalidAgeException("Age must be a valid whole number.");
            }
            validatePatient(id, name, age, disease);
            Patient p = new Patient(id.trim(), name.trim(), age, disease.trim());

            // Try-with-resources ensures BufferedWriter is safely closed
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
                writer.write(p.toCsvLine());
                writer.newLine();
            }
            System.out.println("Record saved successfully!");
        } catch (InvalidAgeException | InvalidPatientDataException e) {
            System.out.println("Validation Error: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        }
    }
    static void displayRecords() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            System.out.println("No records found.");
            return;
        }
        List<Patient> list = new ArrayList<>();
        // Try-with-resources ensures BufferedReader is safely closed
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Patient p = Patient.fromCsvLine(line);
                    if (p != null) {
                        list.add(p);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
            return;
        }
        if (list.isEmpty()) {
            System.out.println("No valid patient records found.");
            return;
        }
        System.out.println("\n....STORED PATIENT RECORDS ....");
        System.out.printf("%-10s | %-18s | %-5s | %-20s\n", "Patient ID", "Name", "Age", "Diagnosis");

        for (Patient p : list) {
            System.out.println(p);
        }
        System.out.println("Total Records: " + list.size());
    }
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int choice = 0;
            do {
                System.out.println("....HOSPITAL PATIENT RECORD SYSTEM....");
                System.out.println("1. Add Patient Record");
                System.out.println("2. Display All Records");
                System.out.println("3. Exit");
                System.out.print("Enter choice: ");
                try {
                    choice = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a number (1-3).");
                    continue;
                }
                switch (choice) {
                    case 1:
                        System.out.print("Enter Patient ID: ");
                        String id = sc.nextLine();
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Age: ");
                        String ageInput = sc.nextLine();
                        System.out.print("Enter Diagnosis: ");
                        String disease = sc.nextLine();
                        addPatient(id, name, ageInput, disease);
                        break;
                    case 2:
                        displayRecords();
                        break;
                    case 3:
                        System.out.println("Exiting program. Thank you!");
                        break;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            } while (choice != 3);
        }
    }
}