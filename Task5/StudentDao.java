import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDao{
    public boolean addStudent(Student s){
        String sql = "INSERT INTO stdm (name,roll,grade,email,phone,course)VALUES(?,?,?,?,?,?)";
        try(Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,s.getName());
            ps.setInt(2,s.getRoll());
            ps.setString(3,s.getGrade());
            ps.setString(4,s.getEmail());
            ps.setString(5,s.getPhone());
            ps.setString(6,s.getCourse());
            return ps.executeUpdate()==1;
        }catch(SQLException e){
            System.err.println("Error adding student: "+e.getMessage());
            return false;
        }
    }

    public boolean updateStudent(Student s){
        String sql = "UPDATE stdm SET name=?,grade=?,email=?,phone=?,course=?WHERE roll=?";
        try(Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1,s.getName());
            ps.setString(2,s.getGrade());
            ps.setString(3,s.getEmail());
            ps.setString(4,s.getPhone());
            ps.setString(5,s.getCourse());
            ps.setInt(6,s.getRoll());
            return ps.executeUpdate()==1;
        }catch(SQLException e){
            System.err.println("Error updating student: "+e.getMessage());
            return false;
        }
    }

    public boolean deleteStudent(int roll){
        String sql = "DELETE FROM stdm WHERE roll=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1, roll);
            return ps.executeUpdate()==1;
        }catch(SQLException e){
            System.err.println("Error deleting student: "+e.getMessage());
            return false;
        }
    }

    public Student getStudentByRoll(int roll){
        String sql = "SELECT * FROM stdm WHERE roll=?";
        try(Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setInt(1,roll);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    return mapRowToStudent(rs);
                }
            }
        } catch(SQLException e){
            System.err.println("Error fetching student: "+e.getMessage());
        }
        return null;
    }

    public List<Student> getAllStudents(){
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM stdm ORDER BY roll";
        try(Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                list.add(mapRowToStudent(rs));
            }
        }catch(SQLException e){
            System.err.println("Error getting students: "+e.getMessage());
        }
        return list;
    }

    private Student mapRowToStudent(ResultSet rs)throws SQLException{
        return new Student(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getInt("roll"),
                rs.getString("grade"),
                rs.getString("email"),
                rs.getString("phone"),
                rs.getString("course")
        );
    }
}
