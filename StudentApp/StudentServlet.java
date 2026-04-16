import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

// 1. Base Class
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }
}

// 2. Email Class
class Email extends Person {
    String email;

    Email(String name, String email) {
        super(name);

        if (!email.contains("@") || !email.contains(".")) {
            System.out.println("Invalid Email! Setting default.");
            this.email = "invalid@email.com";
        } else {
            this.email = email;
        }
    }
}

// 3. Phone Class
class Phone extends Person {
    String phone;

    Phone(String name, String phone) {
        super(name);

        if (phone.length() != 10 || !phone.matches("\\d+")) {
            System.out.println("Invalid Phone! Setting default.");
            this.phone = "0000000000";
        } else {
            this.phone = phone;
        }
    }
}

// 4. Student Class
class Student extends Person {
    int id;
    int marks;
    Email emailObj;
    Phone phoneObj;
    Student next;

    Student(int id, String name, String email, String phone, int marks) {
        super(name);
        this.id = id;
        this.marks = marks;
        this.emailObj = new Email(name, email);
        this.phoneObj = new Phone(name, phone);
        this.next = null;
    }

    void display() {
        System.out.println("ID: " + id +
                ", Name: " + name +
                ", Email: " + emailObj.email +
                ", Phone: " + phoneObj.phone +
                ", Marks: " + marks);
    }
}

// 5. Manager Class
class StudentManager {
    Student head = null;

    void addStudent(int id, String name, String email, String phone, int marks) {

        if (id <= 0 || marks < 0) {
            System.out.println("Invalid ID or Marks!");
            return;
        }

        Student newStudent = new Student(id, name, email, phone, marks);

        if (head == null) {
            head = newStudent;
        } else {
            Student temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newStudent;
        }
    }
}

// 6. Servlet Class (ONLY public class)
@WebServlet("/addStudent")
public class StudentServlet extends HttpServlet {

    static StudentManager sm = new StudentManager();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        int marks = Integer.parseInt(request.getParameter("marks"));

        sm.addStudent(id, name, email, phone, marks);

        response.setContentType("text/html");
        response.getWriter().println("<h2>Student Added Successfully!</h2>");
    }
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));
    String name = request.getParameter("name");
    String email = request.getParameter("email");
    String phone = request.getParameter("phone");
    int marks = Integer.parseInt(request.getParameter("marks"));

    sm.addStudent(id, name, email, phone, marks);

    response.setContentType("text/html");
    PrintWriter out = response.getWriter();

    out.println("<h2>Student Added Successfully!</h2>");
    out.println("<a href='index.html'>Add Another Student</a>");    
    
    //.
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("application/json");
    PrintWriter out = response.getWriter();

    StringBuilder json = new StringBuilder("[");
    Student temp = sm.head;

    while (temp != null) {
        json.append("{")
            .append("\"id\":").append(temp.id).append(",")
            .append("\"name\":\"").append(temp.name).append("\",")
            .append("\"email\":\"").append(temp.emailObj.email).append("\",")
            .append("\"phone\":\"").append(temp.phoneObj.phone).append("\",")
            .append("\"marks\":").append(temp.marks)
            .append("},");

        temp = temp.next;
    }

    if (json.charAt(json.length() - 1) == ',') {
        json.deleteCharAt(json.length() - 1);
    }

    json.append("]");
    out.print(json.toString());
}
}
}