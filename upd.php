<?php
$con = mysqli_connect("localhost", "root", "","info");

if (!$con) 
{
    die ("database connnection failed");
}
if (isset($_GET['id']))
    {
    
 
             $id = $_GET['id'];
            $qry = "select * from student WHERE id=$id";
            $result=mysqli_query($con,$qry);
            $row=mysqli_fetch_assoc($result);
    }        
?>
    
<form action="" method="POST">
    id: <input type="text" name="id" value="<?php echo $row['id']; ?>"><br><br>
    Name: <input type="text" name="name" value="<?php echo $row['name']; ?>"><br><br>
    marks: <input type="text" name="marks" value="<?php echo $row['marks']; ?>"><br><br>
    <input type="submit" name="update" value="Update Record">
</form>

<?php
if(isset($_POST['update']))
    {
        $id=$_POST['id'];
        $name=$_POST['name'];
        $marks=$_POST['marks'];
      

$qry = "UPDATE student SET name='$name', marks='$marks' WHERE id=$id"; 
if(mysqli_query($con,$qry))
    {
        echo "record updated successfully";
        header("Location:dis.php");
    }
}
?>
