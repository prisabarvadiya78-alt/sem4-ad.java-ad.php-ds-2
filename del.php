<?php
$con = mysqli_connect("localhost", "root", "","info");
if (!$con)
{
    die("Connection failed");
}

$id = $_GET['id'];
$qry = "DELETE FROM student WHERE id = $id";

if (mysqli_query($con, $qry)) 
{
    echo "record is deleted";
    header("refresh:1;url=dis.php");

}
else
{  
    echo "Error in deleting record ";
}

?>
