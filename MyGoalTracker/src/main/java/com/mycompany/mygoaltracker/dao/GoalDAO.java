
package com.mycompany.mygoaltracker.dao;
import com.mycompany.mygoaltracker.connection.DBConnection;
import com.mycompany.mygoaltracker.domain.GoalTracker;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;
/**
 *
 * @author CYBER CAFE
 */
public class GoalDAO {
private Connection con;
private Statement stmt;
private PreparedStatement pstmt;

public GoalDAO (){

try{
 this.con=DBConnection.derbyConnection();
 
}catch(Exception exception){
JOptionPane.showMessageDialog(null,exception.getMessage());
}
}
public void save(GoalTracker goal){
int result;



String sql="INSERT INTO Goals(User_ID,Title,Description,Start_Date,End_Date,Status) VALUES (?,?,?,?,?,?)";
try{
pstmt= con.prepareStatement(sql);
       pstmt.setString(1,goal.getUserId());
       pstmt.setString(2,goal.getGoalTitle());
       pstmt.setString(3,goal.getGoalDescription());
       pstmt.setDate(4,Date.valueOf(goal.getStartDate()));
       pstmt.setDate(5,Date.valueOf(goal.getEndDate()));
       pstmt.setString(6,goal.getStatus());
       
       result=pstmt.executeUpdate();
}catch(Exception exception){
JOptionPane.showMessageDialog(null,exception.getMessage())   ; 
}finally{
try{
if(pstmt!=null)
pstmt.close();
}catch(Exception exception){
 JOptionPane.showMessageDialog(null, exception.getMessage());
}
}
}
public ArrayList<GoalTracker>viewAll(){
 ArrayList<GoalTracker>goalList=new ArrayList();   
try{
 
    String viewAllSql= "SELECT* FROM Goals";
    pstmt=this.con.prepareStatement(viewAllSql);
    
    ResultSet rs=pstmt.executeQuery();
if (rs != null){
while ( rs.next() ){
int id = rs.getInt("ID");
                String userId = rs.getString("User_ID");
                String title = rs.getString("Title");
                String description = rs.getString("Description");
                LocalDate startDate = rs.getDate("Start_Date").toLocalDate();
                LocalDate endDate = rs.getDate("End_Date").toLocalDate();
                String status = rs.getString("Status");
System.out.println("DB table Record:"+","+id+","+userId+","+title+","+description+","+startDate
+","+endDate+","+status);
goalList.add(new GoalTracker(id, userId, title, description, startDate, endDate, status));
 }
rs.close();
}
}catch(Exception exception){
JOptionPane.showMessageDialog(null,exception.getMessage());
}
finally{
try{
if(pstmt!=null){
pstmt.close();
}
}catch(Exception exception){
JOptionPane.showMessageDialog(null,exception.getMessage());
}
}
return goalList;
}
public void delete(int id) {
    String sql = "DELETE FROM Goals WHERE ID=?";
    try {
        pstmt = con.prepareStatement(sql);
        pstmt.setInt(1, id);
        pstmt.executeUpdate();
    } catch (Exception exception) {
        JOptionPane.showMessageDialog(null, exception.getMessage());
    } finally {
        try { if (pstmt != null) pstmt.close(); } catch (Exception ex) {}
    }
}
public void update(GoalTracker goal) {
    String sql = "UPDATE Goals SET Title=?, Description=?, Start_Date=?, End_Date=?, Status=? WHERE ID=?";
    try {
        pstmt = con.prepareStatement(sql);
        pstmt.setString(1, goal.getGoalTitle());
        pstmt.setString(2, goal.getGoalDescription());
        pstmt.setDate(3, Date.valueOf(goal.getStartDate()));
        pstmt.setDate(4, Date.valueOf(goal.getEndDate()));
        pstmt.setString(5, goal.getStatus());
        pstmt.setInt(6, goal.getID());

        pstmt.executeUpdate();
    } catch (Exception exception) {
        JOptionPane.showMessageDialog(null, exception.getMessage());
    } finally {
        try { if (pstmt != null) pstmt.close(); } catch (Exception ex) {}
    }
}

}
