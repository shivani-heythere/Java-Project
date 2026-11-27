import java.util.Scanner;

public class CampusGuide {

    static Scanner input = new Scanner(System.in);

    static class DepartmentInfo {
        String issue;
        String department;
        String location;
        String contactDesk;
        String hours;
        String documents;

        DepartmentInfo(String issue, String department, String location,
                       String contactDesk, String hours, String documents) {
            this.issue = issue;
            this.department = department;
            this.location = location;
            this.contactDesk = contactDesk;
            this.hours = hours;
            this.documents = documents;
        }

        void display() {
            System.out.println("\n========== CAMPUSGUIDE RESULT ==========");
            System.out.println("Problem    : " + issue);
            System.out.println("Department : " + department);
            System.out.println("Location   : " + location);
            System.out.println("Ask for    : " + contactDesk);
            System.out.println("Office hrs : " + hours);
            System.out.println("Carry      : " + documents);
            System.out.println("========================================");
        }
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("       CAMPUSGUIDE - STUDENT GUIDE");
        System.out.println("==========================================");

        int choice;

        do {
            showMainMenu();
            choice = readInt("Select an option: ");

            switch (choice) {
                case 1:
                    findDepartment();
                    break;
                case 2:
                    showAllDepartments();
                    break;
                case 3:
                    showQuickFAQs();
                    break;
                case 0:
                    System.out.println("Thank you for using CampusGuide. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0 to 3.");
            }
        } while (choice != 0);

        input.close();
    }

    static void showMainMenu() {
        System.out.println("\n--------------- MAIN MENU ---------------");
        System.out.println("1. Find the right department for my problem");
        System.out.println("2. View all departments");
        System.out.println("3. Frequently asked questions");
        System.out.println("0. Exit");
    }

    static void showCategoryMenu() {
        System.out.println("\n----------- SELECT YOUR PROBLEM -----------");
        System.out.println("1. Fees / payment / refund");
        System.out.println("2. Examination / admit card / result");
        System.out.println("3. Attendance / timetable");
        System.out.println("4. ID card / student documents");
        System.out.println("5. Hostel / room / mess");
        System.out.println("6. Wi-Fi / student portal / login");
        System.out.println("7. Classroom / laboratory / equipment");
        System.out.println("8. Scholarship / student welfare");
        System.out.println("9. Library / book issue");
    }

    static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Switch-case connects each student problem to the correct department.
    static DepartmentInfo getDepartment(int category) {
        switch (category) {
            case 1:
                return new DepartmentInfo(
                    "Fees / payment / refund",
                    "Accounts / Finance Office",
                    "Accounts Office, NYB Ground Floor",
                    "Fee and Scholarship Accounts Counter",
                    "Mon-Fri, 9:00 AM-5:00 PM",
                    "Student ID, fee receipt and transaction reference"
                );
            case 2:
                return new DepartmentInfo(
                    "Examination / admit card / result",
                    "Examination Cell",
                    "DCOE Office, VIB First Floor",
                    "Examination Help Counter",
                    "Mon-Fri, 10:00 AM-4:00 PM",
                    "Student ID, registration number and exam details"
                );
            case 3:
                return new DepartmentInfo(
                    "Attendance / timetable",
                    "Class Coordinator / Academic Office",
                    "Your department office; ask for your class coordinator",
                    "Class Coordinator or Academic Section",
                    "During department office hours",
                    "Student ID, course/semester and attendance dates"
                );
            case 4:
                return new DepartmentInfo(
                    "ID card / student documents",
                    "Student Administration Office",
                    "Administrative Block, Pragati Bhawan First Floor",
                    "Student Records / ID Card Counter",
                    "Mon-Fri, 10:00 AM-4:00 PM",
                    "Student ID or registration details and application"
                );
            case 5:
                return new DepartmentInfo(
                    "Hostel / room / mess",
                    "Hostel Office / Warden",
                    "Your hostel reception or warden's office",
                    "Hostel Warden or Hostel Supervisor",
                    "Contact reception; emergencies follow hostel protocol",
                    "Hostel name, room number and student ID"
                );
            case 6:
                return new DepartmentInfo(
                    "Wi-Fi / student portal / login",
                    "IT Helpdesk",
                    "IT Office, NYB First Floor",
                    "IT Support Technician",
                    "Mon-Fri, 10:00 AM-5:00 PM",
                    "Student login ID, device details and error screenshot"
                );
            case 7:
                return new DepartmentInfo(
                    "Classroom / laboratory / equipment",
                    "Lab In-charge / Estate & Maintenance",
                    "Concerned laboratory or Estate/Maintenance Office",
                    "Lab Technician or Maintenance Supervisor",
                    "During lab/office hours",
                    "Building, room/lab number and equipment details"
                );
            case 8:
                return new DepartmentInfo(
                    "Scholarship / student welfare",
                    "Student Welfare / Scholarship Office",
                    "Administrative Office, NYB Ground Floor",
                    "Scholarship or Student Welfare Coordinator",
                    "Mon-Fri, 10:00 AM-4:00 PM",
                    "Student ID and relevant scholarship documents"
                );
            case 9:
                return new DepartmentInfo(
                    "Library / book issue",
                    "Central Library, NYB Fifth Floor",
                    "Library circulation / issue-return counter",
                    "Librarian or Library Assistant",
                    "As per library opening hours",
                    "Student ID, book title and accession number if available"
                );
            default:
                return null;
        }
    }

    static int selectCategory() {
        showCategoryMenu();

        while (true) {
            int category = readInt("Enter category number (1-9): ");

            switch (category) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    return category;
                default:
                    System.out.println("Please select a number from 1 to 9.");
            }
        }
    }

    static void findDepartment() {
        int category = selectCategory();
        DepartmentInfo info = getDepartment(category);

        if (info != null) {
            info.display();
        } else {
            System.out.println("Department information not found.");
        }
    }

    static void showAllDepartments() {
        System.out.println("\n========== DEPARTMENT DIRECTORY ==========");

        for (int i = 1; i <= 9; i++) {
            DepartmentInfo info = getDepartment(i);
            System.out.println("\n" + i + ". " + info.department);
            System.out.println("   Problem: " + info.issue);
            System.out.println("   Location: " + info.location);
            System.out.println("   Contact: " + info.contactDesk);
            System.out.println("   Hours: " + info.hours);
        }

        System.out.println("\nNote: Replace sample locations and timings with verified college details.");
    }

    static void showQuickFAQs() {
        System.out.println("\n============== QUICK FAQs ==============");

        System.out.println("Q: I paid my fees but the portal shows pending?");
        System.out.println("A: Contact Accounts with your fee receipt and transaction reference.");

        System.out.println("\nQ: My attendance is incorrect?");
        System.out.println("A: Contact your class coordinator with the relevant dates.");

        System.out.println("\nQ: I cannot connect to campus Wi-Fi?");
        System.out.println("A: Contact the IT Helpdesk and share your student login ID and error.");

        System.out.println("\nQ: I lost my ID card?");
        System.out.println("A: Contact Student Administration for the replacement procedure.");

        System.out.println("\nQ: I have a library book issue?");
        System.out.println("A: Contact the Central Library circulation counter.");
    }
}
