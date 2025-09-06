/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

import Connection.db_connection;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.jms.Session;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.FileUploadException;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;





/**
 *
 * @author Asus
 */
@WebServlet(urlPatterns = {"/karthick"})
public class karthick extends HttpServlet {

    /**
     * Processes requests for both HTTP
     * <code>GET</code> and
     * <code>POST</code> methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();
        HttpSession session=request.getSession(true);
        try {
            
            /* TODO output your page here. You may use following sample code. */
            String Name = "", reg_no = "", Dept = "", course = "", age = "", email_id = "", DOB = "", phone_no = "", password = "";
            String saveFile = "";
            
            DiskFileItemFactory factory = new DiskFileItemFactory();
            factory.setSizeThreshold(4012);
            ServletFileUpload upload = new ServletFileUpload(factory);
             List items = null;
            try {
                items = upload.parseRequest(request);
            } catch (FileUploadException e) {
                e.printStackTrace();
            }
            byte[] data = null;
            
            
            String fileName = null;
// Process the uploaded items
            Iterator iter = items.iterator();
            while (iter.hasNext()) {
                FileItem item = (FileItem) iter.next();

                if (item.isFormField()) {
                    //processFormField(item);

                    String name = item.getFieldName();
                    String value = item.getString();

                    if (name.equalsIgnoreCase("Name")) {
                        Name = value;
                        System.out.println("Name" + Name);
                    } 
                    
                  else  if (name.equalsIgnoreCase("reg_no")) {
                        reg_no = value;
                        System.out.println("reg_no" + reg_no);
                    } 
                  else  if (name.equalsIgnoreCase("Dept")) {
                        Dept = value;
                        System.out.println("Dept" + Dept);
                    } 
                  else  if (name.equalsIgnoreCase("course")) {
                        course = value;
                        System.out.println("course" + course);
                    } 
                  else  if (name.equalsIgnoreCase("age")) {
                        age = value;
                        System.out.println("age" + age);
                    } 
                   else  if (name.equalsIgnoreCase("email_id")) {
                        email_id = value;
                        System.out.println("email_id" + email_id);
                    } 
                  else  if (name.equalsIgnoreCase("DOB")) {
                        DOB = value;
                        System.out.println("DOB" + DOB);
                    }
                  else  if (name.equalsIgnoreCase("phone_no")) {
                        phone_no = value;
                        System.out.println("phone_no" + phone_no);
                  }
                  else  if (name.equalsIgnoreCase("password")) {
                        password = value;
                        System.out.println("password" + password);
                    }
                  
                    else  {
                        System.out.println("ERROR");
                    }
                } else {
                    data = item.get();
                    fileName = item.getName();
                }
            }
            saveFile = fileName;
                    String path1 = request.getSession().getServletContext().getRealPath("/");
              // String patt=path.replace("\\build", "");
               
               String strPath1 = path1+"\\"+saveFile;
            File ff1 = new File(strPath1);
            FileOutputStream fileOut1 = new FileOutputStream(ff1);
            fileOut1.write(data, 0, data.length);
            fileOut1.flush();
            fileOut1.close();
        out.println(saveFile);
        
        
        FileInputStream fis11 = null;
File image1 = null;
//FileInputStream fis11 = null;
File image11 = null;
	Connection con7=null;
	PreparedStatement st7=null;
      
       
PreparedStatement st11=null;

image1 = new File(strPath1);
fis11 = new FileInputStream(image1);
        
       

     Class.forName("com.mysql.jdbc.Driver");
     con7 = DriverManager.getConnection("jdbc:mysql://localhost:3306/karthick_raj","root","admin");
  
 
   
     
         
String query="Select * from student_table where email_id='"+email_id+"'";
System.out.println(query);
            Statement st=con7.createStatement();
ResultSet rs=st.executeQuery(query);

if(rs.next())
{
    
    session.setAttribute("msg","Already exist Please Check Values");
      response.sendRedirect("student_reg.jsp");  
}
else
{
        st7 =con7.prepareStatement("insert into student_table values (?,?,?,?,?,?,?,?,?,?,?)");

st7.setInt(1,0);
st7.setString(2,Name);
st7.setString(3,reg_no);
st7.setString(4,Dept);
st7.setString(5,course);
st7.setString(6,age);
st7.setString(7,email_id);
st7.setString(9,DOB);
st7.setString(10,phone_no);
st7.setString(11,password);

if(fileName != "")
        st7.setBinaryStream(8, (InputStream)fis11, (int)(image1.length()));
else
    st7.setBinaryStream(8,null);

      int i =st7.executeUpdate();
     session.setAttribute("msg","Successfully Login");
      response.sendRedirect("Student_reg.jsp");
}   
      
        }
        catch(Exception e)
        {
       out.println(e);
        }
        finally {            
            out.close();
        }
    }


    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP
     * <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
 
}
