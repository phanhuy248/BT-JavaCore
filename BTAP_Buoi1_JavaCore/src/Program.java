import java.time.LocalDate;

public class Program {
    public static void main(String[] args) {
        Department department1 = new Department(1,"Sale");
        Department department2 = new Department(2,"Marketing");
        Department department3 = new Department(3,"Nhân sự");

        System.out.println("---------Department-------------");
        System.out.println("Department ID : "+department1.getDepartmentId());
        System.out.println("Department Name : "+department1.getDepartmentName());
        System.out.println("Department ID : "+department2.getDepartmentId());
        System.out.println("Department Name : "+department2.getDepartmentName());
        System.out.println("Department ID : "+department3.getDepartmentId());
        System.out.println("Department Name : "+department3.getDepartmentName());
        System.out.println();

        Position position1 = new Position(1,PositionName.Dev);
        Position position2 = new Position(2,PositionName.PM);
        Position position3 = new Position(3,PositionName.Scrum_Master);

        System.out.println("---------Position-------------");
        System.out.println("Position ID : "+position1.getPositionId());
        System.out.println("Position Name : "+position1.getPositionName());
        System.out.println("Position ID : "+position2.getPositionId());
        System.out.println("Position Name : "+position2.getPositionName());
        System.out.println("Position ID : "+position3.getPositionId());
        System.out.println("Position Name : "+position3.getPositionName());
        System.out.println();

        Account account1 = new Account(1,"nguyenvana@gmail.com","vana123","Nguyễn Văn A",department3,position2, LocalDate.of(2025,12,12));
        Account account2 = new Account(2,"nguyenvanb@gmail.com","b1234","Nguyễn Văn B",department2,position1, LocalDate.of(2025,11,11));
        Account account3 = new Account(3,"huyphan@gmail.com","huyphan123","Phan Quang Huy",department1,position3, LocalDate.of(2025,12,12));

        System.out.println("---------Account-------------");
        System.out.println("Account ID : "+account1.getAccountId());
        System.out.println("Email : "+account1.getEmail());
        System.out.println("User Name : "+account1.getUserName());
        System.out.println("Full Name : "+account1.getFullName());
        System.out.println("Department ID : "+account1.getDepartment().getDepartmentId());
        System.out.println("Position ID : "+account1.getPosition().getPositionId());
        System.out.println("Create Date : "+account1.getCreateDate());
        System.out.println();

        Group group1 = new Group(1, "Java Developers", account1, LocalDate.of(2023, 4, 1));
        Group group2 = new Group(2, "QA Team", account2, LocalDate.of(2023, 4, 5));
        Group group3 = new Group(3, "Project Management", account3, LocalDate.of(2023, 4, 10));

        System.out.println("---------Group-------------");
        System.out.println("Group ID : "+group1.getGroupId());
        System.out.println("Group Name : "+group1.getGroupName());
        System.out.println("Creator ID : "+group1.getCreator().getAccountId());
        System.out.println("Create Date : "+group1.getCreateDate());
        System.out.println();

        GroupAccount ga1 = new GroupAccount(group1, account1, LocalDate.of(2023, 4, 1));
        GroupAccount ga2 = new GroupAccount(group1, account2, LocalDate.of(2023, 4, 3));
        GroupAccount ga3 = new GroupAccount(group2, account2, LocalDate.of(2023, 4, 5));

        System.out.println("---------GroupAccount-------------");
        System.out.println("Group ID : "+ga1.getGroup().getGroupId());
        System.out.println("Account ID : "+ga1.getAccount().getAccountId());
        System.out.println("Create Date : "+ga1.getJoinDate());
        System.out.println();

        TypeQuestion type1 = new TypeQuestion(1,TypeName.Essay);
        TypeQuestion type2 = new TypeQuestion(2,TypeName.Multiple_Choice);

        System.out.println("---------TypeQuestion-------------");
        System.out.println("Type ID : "+type1.getTypeId());
        System.out.println("Type Name : "+type1.getTypeName());
        System.out.println();

        CategoryQuestion cat1 = new CategoryQuestion(1, "Java");
        CategoryQuestion cat2 = new CategoryQuestion(2, "SQL");
        CategoryQuestion cat3 = new CategoryQuestion(3, "Python");

        System.out.println("---------CategoryQuestion-------------");
        System.out.println("Category ID : "+cat1.getCategoryId());
        System.out.println("Category Name : "+cat1.getCategoryName());
        System.out.println();

        Question q1 = new Question(1, "Java có phải ngôn ngữ lập trình hướng đối tượng ?",
                cat1, type1, account1, LocalDate.of(2023, 5, 1));
        Question q2 = new Question(2, "Câu lệnh tạo 1 class trong java",
                cat1, type2, account1, LocalDate.of(2023, 5, 2));
        Question q3 = new Question(3, "Sql là viết tắt của gì ?",
                cat2, type2, account2, LocalDate.of(2023, 5, 3));

        System.out.println("---------Question-------------");
        System.out.println("Question ID : "+q1.getQuestionId());
        System.out.println("Content : "+q1.getContent());
        System.out.println("Category ID : "+q1.getCategoryQuestion().getCategoryId());
        System.out.println("Type ID : "+q1.getTypeQuestion().getTypeId());
        System.out.println("Creator ID : "+q1.getCreator().getAccountId());
        System.out.println("Create Date : "+q1.getCreateDate());
        System.out.println();

        Answer ans1 = new Answer(1, "có", q2, true);
        Answer ans2 = new Answer(2, "interface", q2, false);
        Answer ans3 = new Answer(3, "Structured Query Language", q3, true);

        System.out.println("---------Answer-------------");
        System.out.println("Answer ID : "+ans1.getAnswerId());
        System.out.println("Content : "+ans1.getContent());
        System.out.println("Question ID : "+ans1.getQuestion().getQuestionId());
        System.out.println("isCorrect : "+ans1.isCorrect());
        System.out.println();

        Exam exam1 = new Exam(1, "JAVA_01", "Java Fundamentals Test",
                cat1, 60, account1, LocalDate.of(2023, 6, 1));
        Exam exam2 = new Exam(2, "SQL_01", "SQL Basic Test",
                cat2, 45, account2, LocalDate.of(2023, 6, 5));
        Exam exam3 = new Exam(3, "JAVA_02", "Java Advanced Test",
                cat1, 90, account3, LocalDate.of(2023, 6, 10));

        System.out.println("---------Exam-------------");
        System.out.println("Exam iD :"+exam1.getExamId());
        System.out.println("Code :"+exam1.getCode());
        System.out.println("Title :"+exam1.getTitle());
        System.out.println("Category ID :"+exam1.getCategoryQuestion().getCategoryId());
        System.out.println("Duration : "+exam1.getDuration());
        System.out.println("Creator ID : "+exam1.getCreator().getAccountId());
        System.out.println("Create Date : "+exam1.getCreateDate());
        System.out.println();

        ExamQuestion eq1 = new ExamQuestion(exam1, q1);
        ExamQuestion eq2 = new ExamQuestion(exam1, q2);
        ExamQuestion eq3 = new ExamQuestion(exam2, q3);

        System.out.println("---------ExamQuestion-------------");
        System.out.println("Exam ID : "+eq1.getExam().getExamId());
        System.out.println("Question ID : "+eq1.getQuestion().getQuestionId());
        System.out.println();


    }
}