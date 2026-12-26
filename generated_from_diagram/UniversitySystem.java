import java.util.*;

public class UniversitySystem {

	/**
	 * ---------- main (демонстрация) ----------
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO - implement UniversitySystem.main
		throw new UnsupportedOperationException();
	}


	/**
	 * ---------- University ----------
	 */
	static class University {

		private String name;
		private int numberOfEmployees;
		private Collection<Faculty> faculties = new ArrayList<>();

		public String getName() {
			return this.name;
		}

		public int getNumberOfEmployees() {
			return this.numberOfEmployees;
		}

		/**
		 * 
		 * @param name
		 * @param numberOfEmployees
		 */
		public University(String name, int numberOfEmployees) {
			// TODO - implement University.University
			throw new UnsupportedOperationException();
		}

		/**
		 * 
		 * @param f
		 */
		public void addFaculty(Faculty f) {
			// TODO - implement University.addFaculty
			throw new UnsupportedOperationException();
		}

		public java.util.List<Faculty> getFaculties() {
			// TODO - implement University.getFaculties
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Faculty ----------
	 */
	static class Faculty {

		private String name;
		private Employee dean;
		private Collection<Institute> institutes = new ArrayList<>();

		public String getName() {
			return this.name;
		}

		public Employee getDean() {
			return this.dean;
		}

		public void setDean(Employee dean) {
			this.dean = dean;
		}

		/**
		 * 
		 * @param name
		 */
		public Faculty(String name) {
			// TODO - implement Faculty.Faculty
			throw new UnsupportedOperationException();
		}

		/**
		 * 
		 * @param i
		 */
		public void addInstitute(Institute i) {
			// TODO - implement Faculty.addInstitute
			throw new UnsupportedOperationException();
		}

		public java.util.List<Institute> getInstitutes() {
			// TODO - implement Faculty.getInstitutes
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Institute ----------
	 */
	static class Institute {

		private String name;
		private String address;
		private Collection<ResearchAssociate> associates = new ArrayList<>();

		public String getName() {
			return this.name;
		}

		public String getAddress() {
			return this.address;
		}

		/**
		 * 
		 * @param name
		 * @param address
		 */
		public Institute(String name, String address) {
			// TODO - implement Institute.Institute
			throw new UnsupportedOperationException();
		}

		/**
		 * 
		 * @param r
		 */
		public void addResearchAssociate(ResearchAssociate r) {
			// TODO - implement Institute.addResearchAssociate
			throw new UnsupportedOperationException();
		}

		public java.util.List<ResearchAssociate> getResearchAssociates() {
			// TODO - implement Institute.getResearchAssociates
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Employee (abstract) ----------
	 */
	abstract static class Employee {

		protected int ssNo;
		protected String name;
		protected String email;

		public int getSsNo() {
			return this.ssNo;
		}

		public String getName() {
			return this.name;
		}

		public String getEmail() {
			return this.email;
		}

		/**
		 * 
		 * @param ssNo
		 * @param name
		 * @param email
		 */
		public Employee(int ssNo, String name, String email) {
			// TODO - implement Employee.Employee
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- ResearchAssociate ----------
	 */
	static class ResearchAssociate extends Employee {

		private String fieldOfStudy;
		private Collection<Participation> participations = new ArrayList<>();

		public String getFieldOfStudy() {
			return this.fieldOfStudy;
		}

		/**
		 * 
		 * @param ssNo
		 * @param name
		 * @param email
		 * @param fieldOfStudy
		 */
		public ResearchAssociate(int ssNo, String name, String email, String fieldOfStudy) {
			// TODO - implement ResearchAssociate.ResearchAssociate
			throw new UnsupportedOperationException();
		}

		/**
		 * 
		 * @param project
		 * @param hours
		 */
		public void addProject(Project project, int hours) {
			// TODO - implement ResearchAssociate.addProject
			throw new UnsupportedOperationException();
		}

		public java.util.List<Participation> getParticipations() {
			// TODO - implement ResearchAssociate.getParticipations
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- AdministrativeEmployee ----------
	 */
	static class AdministrativeEmployee extends Employee {

		private String position;

		public String getPosition() {
			return this.position;
		}

		/**
		 * 
		 * @param ssNo
		 * @param name
		 * @param email
		 * @param position
		 */
		public AdministrativeEmployee(int ssNo, String name, String email, String position) {
			// TODO - implement AdministrativeEmployee.AdministrativeEmployee
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Lecturer ----------
	 */
	static class Lecturer extends ResearchAssociate {

		private Collection<Course> courses = new ArrayList<>();

		/**
		 * 
		 * @param ssNo
		 * @param name
		 * @param email
		 * @param fieldOfStudy
		 */
		public Lecturer(int ssNo, String name, String email, String fieldOfStudy) {
			// TODO - implement Lecturer.Lecturer
			throw new UnsupportedOperationException();
		}

		/**
		 * 
		 * @param c
		 */
		public void addCourse(Course c) {
			// TODO - implement Lecturer.addCourse
			throw new UnsupportedOperationException();
		}

		public java.util.List<Course> getCourses() {
			// TODO - implement Lecturer.getCourses
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Project ----------
	 */
	static class Project {

		private String name;
		private java.util.Date start;
		private java.util.Date end;

		public String getName() {
			return this.name;
		}

		public java.util.Date getStart() {
			return this.start;
		}

		public java.util.Date getEnd() {
			return this.end;
		}

		/**
		 * 
		 * @param name
		 * @param start
		 * @param end
		 */
		public Project(String name, java.util.Date start, java.util.Date end) {
			// TODO - implement Project.Project
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Course ----------
	 */
	static class Course {

		private int id;
		private String name;
		private float hours;

		public int getId() {
			return this.id;
		}

		public String getName() {
			return this.name;
		}

		public float getHours() {
			return this.hours;
		}

		/**
		 * 
		 * @param id
		 * @param name
		 * @param hours
		 */
		public Course(int id, String name, float hours) {
			// TODO - implement Course.Course
			throw new UnsupportedOperationException();
		}

	}


	/**
	 * ---------- Participation (association class) ----------
	 */
	static class Participation {

		private ResearchAssociate researchAssociate;
		private Project project;
		private int hours;

		public ResearchAssociate getResearchAssociate() {
			return this.researchAssociate;
		}

		public Project getProject() {
			return this.project;
		}

		public int getHours() {
			return this.hours;
		}

		/**
		 * 
		 * @param r
		 * @param p
		 * @param hours
		 */
		public Participation(ResearchAssociate r, Project p, int hours) {
			// TODO - implement Participation.Participation
			throw new UnsupportedOperationException();
		}

	}

}
