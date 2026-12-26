import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class UniversitySystem {

    // ---------- University ----------
    static class University {
        private String name;
        private int numberOfEmployees;
        private List<Faculty> faculties = new ArrayList<>();

        public University(String name, int numberOfEmployees) {
            this.name = name;
            this.numberOfEmployees = numberOfEmployees;
        }

        public String getName() { return name; }
        public int getNumberOfEmployees() { return numberOfEmployees; }
        public void addFaculty(Faculty f) { faculties.add(f); }
        public List<Faculty> getFaculties() { return faculties; }
    }

    // ---------- Faculty ----------
    static class Faculty {
        private String name;
        private Employee dean;
        private List<Institute> institutes = new ArrayList<>();

        public Faculty(String name) { this.name = name; }

        public String getName() { return name; }
        public void setDean(Employee dean) { this.dean = dean; }
        public Employee getDean() { return dean; }
        public void addInstitute(Institute i) { institutes.add(i); }
        public List<Institute> getInstitutes() { return institutes; }
    }

    // ---------- Institute ----------
    static class Institute {
        private String name;
        private String address;
        private List<ResearchAssociate> associates = new ArrayList<>();

        public Institute(String name, String address) {
            this.name = name;
            this.address = address;
        }

        public String getName() { return name; }
        public String getAddress() { return address; }
        public void addResearchAssociate(ResearchAssociate r) { associates.add(r); }
        public List<ResearchAssociate> getResearchAssociates() { return associates; }
    }

    // ---------- Employee (abstract) ----------
    static abstract class Employee {
        protected int ssNo;
        protected String name;
        protected String email;

        public Employee(int ssNo, String name, String email) {
            this.ssNo = ssNo;
            this.name = name;
            this.email = email;
        }

        public int getSsNo() { return ssNo; }
        public String getName() { return name; }
        public String getEmail() { return email; }
    }

    // ---------- ResearchAssociate ----------
    static class ResearchAssociate extends Employee {
        private String fieldOfStudy;
        private List<Participation> participations = new ArrayList<>();

        public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
            super(ssNo, name, email);
            this.fieldOfStudy = fieldOfStudy;
        }

        public String getFieldOfStudy() { return fieldOfStudy; }

        public void addProject(Project project, int hours) {
            participations.add(new Participation(this, project, hours));
        }

        public List<Participation> getParticipations() { return participations; }
    }

    // ---------- AdministrativeEmployee ----------
    static class AdministrativeEmployee extends Employee {
        private String position;

        public AdministrativeEmployee(int ssNo, String name, String email, String position) {
            super(ssNo, name, email);
            this.position = position;
        }

        public String getPosition() { return position; }
    }

    // ---------- Lecturer ----------
    static class Lecturer extends ResearchAssociate {
        private List<Course> courses = new ArrayList<>();

        public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
            super(ssNo, name, email, fieldOfStudy);
        }

        public void addCourse(Course c) { courses.add(c); }
        public List<Course> getCourses() { return courses; }
    }

    // ---------- Project ----------
    static class Project {
        private String name;
        private Date start;
        private Date end;

        public Project(String name, Date start, Date end) {
            this.name = name;
            this.start = start;
            this.end = end;
        }

        public String getName() { return name; }
        public Date getStart() { return start; }
        public Date getEnd() { return end; }
    }

    // ---------- Course ----------
    static class Course {
        private int id;
        private String name;
        private float hours;

        public Course(int id, String name, float hours) {
            this.id = id;
            this.name = name;
            this.hours = hours;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public float getHours() { return hours; }
    }

    // ---------- Participation (association class) ----------
    static class Participation {
        private ResearchAssociate researchAssociate;
        private Project project;
        private int hours;

        public Participation(ResearchAssociate r, Project p, int hours) {
            this.researchAssociate = r;
            this.project = p;
            this.hours = hours;
        }

        public int getHours() { return hours; }
        public Project getProject() { return project; }
        public ResearchAssociate getResearchAssociate() { return researchAssociate; }
    }

    // ---------- main (демонстрация) ----------
    public static void main(String[] args) {
        University uni = new University("VSU", 1000);

        Faculty f1 = new Faculty("FKN");
        uni.addFaculty(f1);

        Institute i1 = new Institute("Information Technologies", "Voronezh, Universitetskaya sq. 1");
        f1.addInstitute(i1);

        AdministrativeEmployee dean = new AdministrativeEmployee(111, "Ivanov", "ivanov@uni.ru", "Dean");
        f1.setDean(dean);

        Lecturer lect = new Lecturer(222, "Petrov", "petrov@uni.ru", "AI");
        i1.addResearchAssociate(lect);

        Project p = new Project("AI Research", new Date(), new Date());
        lect.addProject(p, 10);

        Course c = new Course(101, "Java Basics", 4.0f);
        lect.addCourse(c);

        System.out.println("University: " + uni.getName() + ", employees: " + uni.getNumberOfEmployees());
        System.out.println("Faculty: " + f1.getName() + ", dean: " + f1.getDean().getName());
        System.out.println("Institute: " + i1.getName() + ", address: " + i1.getAddress());
        System.out.println("Lecturer: " + lect.getName() + ", field: " + lect.getFieldOfStudy());
        System.out.println("Project: " + p.getName() + ", hours: " + lect.getParticipations().get(0).getHours());
        System.out.println("Course: " + c.getName() + ", hours/week: " + c.getHours());
    }
}
