<form action="" method="POST">
    
    name:<input type="text" name="name"><br><br>
    marks:<input type="text" name="marks"><br><br>
    submit:<input type="submit" name="submit" value="submit"><br><br>
</form>

<?php
$con = mysqli_connect("localhost", "root", "","info");

if (!$con)
{
    die("connection is not done");
}

if (isset($_POST['submit']))
{

    $name = $_POST['name'];
    $marks = $_POST['marks'];

    $qry = "INSERT INTO student(name, marks) VALUES('$name', '$marks')";
    
    if (mysqli_query($con, $qry))
        {
        header("Location:dis.php");            
        }
        
     }   
?>





