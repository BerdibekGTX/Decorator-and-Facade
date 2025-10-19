class UserSystem {
    public void registerUser(String name) {
        System.out.println("User '" + name + "' registered.");
    }
}

class PaymentSystem {
    public void processPayment(double amount) {
        System.out.println("Payment of $" + amount + " processed.");
    }
}

class ContentSystem {
    public void unlockCourse(String courseName) {
        System.out.println("Access granted to course: " + courseName);
    }
}

class ProgressSystem {
    public void startTracking(String name, String courseName) {
        System.out.println("Tracking progress for " + name + " in " + courseName);
    }
}

class EducationFacade {
    private UserSystem userSystem;
    private PaymentSystem paymentSystem;
    private ContentSystem contentSystem;
    private ProgressSystem progressSystem;

    public EducationFacade() {
        userSystem = new UserSystem();
        paymentSystem = new PaymentSystem();
        contentSystem = new ContentSystem();
        progressSystem = new ProgressSystem();
    }

    public void enrollCourse(String userName, String courseName, double amount) {
        userSystem.registerUser(userName);
        paymentSystem.processPayment(amount);
        contentSystem.unlockCourse(courseName);
        progressSystem.startTracking(userName, courseName);
        System.out.println("Enrollment complete ✅");
    }
}

public class Facade {
    public static void main(String[] args) {
        EducationFacade platform = new EducationFacade();
        platform.enrollCourse("Berdibek", "Software Design Patterns", 100.0);
    }
}
