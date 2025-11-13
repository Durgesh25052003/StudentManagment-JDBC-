package StudentApp;

import java.sql.*;
import java.util.Scanner;


public class StudentApp {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:mysql://localhost:3306/studdb?allowPublicKeyRetrieval=true&useSSL=false";
        String username="root";
        String password="DUnasa_123";

        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(url,username,password);
            System.out.println("Connection Eshtablished✅");
            while(true){
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1) Add Student");
                System.out.println("2) Update Student City");
                System.out.println("3) Delete Student");
                System.out.println("4) View All Students");
                System.out.println("5) Top Students");
                System.out.println("6) Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch(choice){
                    case 1 :
                        addStudent(conn,sc);
                        break;
                    case 2 :
                        System.out.println("Enter the roll...");
                        int roll= sc.nextInt();
                        updateStudent(conn,sc,roll);
                        break;
                    case 3 :
                        System.out.println("Enter the Roll number");
                        int rollNo=sc.nextInt();
                        deleteStudent(conn,rollNo);
                        break;
                    case 4 :
                        //Viewing function
                        viewStudents(conn,sc);
                        break;
                    case 5 :
                        getTopStudents(conn,sc);
                        break;
                    case 6:
                        System.out.println("Existing...");
                        conn.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid Choice...");
                }
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    // Adding Function
    static void addStudent(Connection conn, Scanner sc) throws SQLException {
       System.out.println("Enter the name...");
       String name=sc.nextLine();
       System.out.println("Enter the roll...");
       int roll= sc.nextInt();
       System.out.println("Enter the Grade...");
       String grade=sc.next();
       try{
           String sql = "INSERT INTO classa(Name,Roll,Grade) values(?,?,?)";
           PreparedStatement ps=conn.prepareStatement(sql);
           ps.setString(1,name);
           ps.setInt(2,roll);
           ps.setString(3,grade);
           int rows=ps.executeUpdate();
           System.out.print(" %d Rows Affected " + rows);
       }catch(SQLException e){
           System.out.print("An Error Occured:" + e.getMessage());
       }
    }

    //Updating Function
    static void updateStudent(Connection conn, Scanner sc, int Roll) throws SQLException{
        String name;
        String grade;
        int roll;
        System.out.println("What you wanna update");
        System.out.println("1) Update Name");
        System.out.println("2) Update Student roll");
        System.out.println("3) Update Grade");
        int choice= sc.nextInt();
        switch(choice){
            case 1 :
                System.out.println("Enter the name...");
                name=sc.nextLine();
                String sqlName= "UPDATE classa SET Name= ? WHERE Roll=? ";
                PreparedStatement psName= conn.prepareStatement(sqlName);
                psName.setString(1,name);
                psName.setInt(2,Roll);
                int rows=psName.executeUpdate();
                System.out.print(" %d Rows Affected " + rows);
                break;
            case 2 :
                System.out.println("Enter the Roll...");
                roll=sc.nextInt();
                String sqlRoll= "UPDATE classa SET Roll=? WHERE Roll=? ";
                PreparedStatement psRoll= conn.prepareStatement(sqlRoll);
                psRoll.setInt(1,roll);
                psRoll.setInt(2,Roll);
                int rows1=psRoll.executeUpdate();
                System.out.printf(" %d Rows Affected " + rows1);
                break;
            case 3:
                System.out.print("Enter the Grade:");
                grade=sc.next();
                String sqlGrade= "UPDATE classa SET Grade= ? WHERE Roll=? ";
                PreparedStatement psGrade= conn.prepareStatement(sqlGrade);
                psGrade.setString(1,grade);
                psGrade.setInt(2,Roll);
                int rows2=psGrade.executeUpdate();
                System.out.printf(" %d Rows Affected 4" ,rows2);
                break;
            default :
                System.out.println("Invalid Choice...");
        }
    }

    // Delete Student

    static void deleteStudent(Connection conn,int Roll) throws SQLException{
        try{
            String sql="Delete from classa Where Roll=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1,Roll);
            int rows=ps.executeUpdate();
            System.out.printf(" %d Rows Affected " + rows);
        }catch (SQLException e){
            System.out.print("An Error Occured:" + e.getMessage());
        }
    }

    static void viewStudents(Connection conn, Scanner sc){
        try{
            /*String sql="SELECT * from classa";
            PreparedStatement ps= conn.prepareStatement(sql);
            ResultSet rs= ps.executeQuery(); */
            CallableStatement cs =conn.prepareCall("{ call getAllStudents()}");
            ResultSet rs=cs.executeQuery();
            System.out.printf("%-15s  %-20s   %-15s  %-15s \n" ,"Name","Roll","Grade" ,"Marks");
            while(rs.next()){
                System.out.printf("%-15s   %-20s  %-15s   %-15s \n" , rs.getString("Name"), rs.getInt("Roll"),rs.getString("Grade"), rs.getInt("marks"));
            }
        }catch(SQLException e){
            System.out.println("Error Occured");
            e.printStackTrace();
        }
    }

    public static void getTopStudents(Connection conn , Scanner sc) throws SQLException {
        System.out.println("Enter the minimum Marks");
        int minMarks= sc.nextInt();
        CallableStatement cs= conn.prepareCall("{call getTopStudents(?)}");
        cs.setInt(1,minMarks);
        ResultSet rs=cs.executeQuery();
        System.out.printf("%-15s  %-20s   %-15s  %-15s \n" ,"Name","Roll","Grade" ,"Marks");
        while(rs.next()){
            System.out.printf("%-15s   %-20s  %-15s   %-15s \n" , rs.getString("Name"), rs.getInt("Roll"),rs.getString("Grade"), rs.getInt("marks"));
        }
    }
}
