import com.mysql.cj.jdbc.ConnectionGroup;
import com.mysql.cj.x.protobuf.MysqlxCrud;
import java.sql.*;
public class student {
    public static void main(String[] args) throws SQLException{
        String url="jdbc:mysql://localhost:3306/project";
        String user_name="root";
        String password="Kanna@131005";
        Connection con=DriverManager.getConnection(url,user_name,password);
        Statement st=con.createStatement();
        int roll_num=2;
        String tname="ram";
        int mark=100;
        String email="kanna@gmail.com";
        String sql="insert into seminor values(?,?,?,?)";
        PreparedStatement tl=con.prepareStatement(sql);
        tl.setInt(1,roll_num);
        tl.setString(2,tname);
        tl.setInt(3,mark);
        tl.setString(4,email);
        //String sql="insert into seminor values"+"("+roll_num+",'"+tname+"',"+mark+",'"+email+"')";
        tl.executeUpdate();
        //String sql="delete from seminor where num=1";
        //String sql="alter table seminor add email varchar(20)";
        //st.executeUpdate(sql);
        //String sql="insert into seminor values (1,'Team-1',50)";
        //int ans=st.executeUpdate(sql);
        //System.out.println(ans+"rows affected");
        //String sql="create table Seminor(num int,std varchar(20),mark int)";
        //st.executeUpdate(sql);

        //String sql="select*from stud";
        //ResultSet rs=st.executeQuery(sql);
        //rs.next();
        //System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+ rs.getInt(3));
        //while (rs.next()){
        // System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+ rs.getInt(3));
        //}
        con.close();

    }
}