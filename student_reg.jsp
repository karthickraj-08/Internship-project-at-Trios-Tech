<%-- 
    Document   : student_reg
    Created on : Jan 21, 2025, 12:27:10 PM
    Author     : Asus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>STUDENT REGISTER</title>
    </head>
    <h>STUDENT REGISTER</h>
    <body>
        <nav>
            <ul>
                <li><a href="student_reg.jsp">staff register</a></li>
                <li><a href="student_login.jsp">staff login</a></li>
                <li><a href="index.jsp">student register</a></li>
                <li><a href="student_login.jsp">student login</a></li>
            </ul>
        </nav>
       <form action="register" enctype="multipart/form-data" method="post" onsubmit="return Validate_Data(true)">
 <table>
 <tr>
 <td>Student_id</td>
 <td><input type="number" name="id"></td>
 </tr>
 <tr>
 <td>Name</td>
 <td><input type="text" name="name"></td>
 </tr>
 <tr>
 <td>EMAIL ID</td>
 <td><input type="text" name="email_id"></td>
 </tr>
 <tr>
 <td>Password</td>
 <td><input type="password" name="password"></td>
 </tr>
 <tr>
 <td>Register Number</td>
 <td><input type="number" name="reg_no"></td>
 </tr>
 <tr>
 <td>Department</td>
 <td><input type="text" name="Dept"></td>
 </tr>
 <tr>
 <td>Course</td>
 <td><input type="text" name="courset"></td>
 </tr>
 <tr>
 <td>Date of Birth</td>
 <td><input type="number" name="DOB"></td>
 </tr>
  <tr>
 <td>Age</td>
 <td><input type="number" name="age"></td>
 </tr>
 <tr>
 <td>Phone Number</td>
 <td><input type="number" name="phone_no"></td>
 </tr>
 <tr>
 <td>image</td>
 <td><input type="file" value="" id="Image" name="Image" required></td>
 </tr>
 <tr>
 <BR>
 </table>
 <td>SUBMIT</td>
 <td><input type="submit" value="REGISTER"></td>
 </tr>
 
 </form>
    </body>
</html>
