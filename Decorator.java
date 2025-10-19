interface Course {
    String getDescription();
    double getPrice();
}

class BasicCourse implements Course {
    @Override
    public String getDescription() {
        return "Basic Online Course";
    }

    @Override
    public double getPrice() {
        return 100.0;
    }
}

abstract class CourseDecorator implements Course {
    protected Course decoratedCourse;

    public CourseDecorator(Course decoratedCourse) {
        this.decoratedCourse = decoratedCourse;
    }

    public String getDescription() {
        return decoratedCourse.getDescription();
    }

    public double getPrice() {
        return decoratedCourse.getPrice();
    }
}

class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription() + " + Certificate";
    }

    @Override
    public double getPrice() {
        return decoratedCourse.getPrice() + 50.0;
    }
}

class MentorSupportDecorator extends CourseDecorator {
    public MentorSupportDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription() + " + Mentor Support";
    }

    @Override
    public double getPrice() {
        return decoratedCourse.getPrice() + 100.0;
    }
}

class HomeworkDecorator extends CourseDecorator {
    public HomeworkDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String getDescription() {
        return decoratedCourse.getDescription() + " + Homework Assignments";
    }

    @Override
    public double getPrice() {
        return decoratedCourse.getPrice() + 30.0;
    }
}

public class Decorator {
    public static void main(String[] args) {
        Course course = new BasicCourse();
        course = new HomeworkDecorator(course);
        course = new CertificateDecorator(course);
        course = new MentorSupportDecorator(course);

        System.out.println(course.getDescription());
        System.out.println("Total price: $" + course.getPrice());
    }
}
