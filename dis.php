<table border="1">
    <tr>
        <th>id</th>
        <th>name</th>
        <th>marks</th>
        <th>delete</th>
        <th>update</th>
    </tr>

<?php
$con = mysqli_connect("localhost", "root", "","info");
if (!$con) 
{
         die("Connection failed"); 
}

$qry = "SELECT * FROM student";
$result = mysqli_query($con, $qry);


if (mysqli_num_rows($result) > 0) 
{
    

    while ($row = mysqli_fetch_assoc($result))
    {
        echo "<tr>";
        echo "<td>" . $row['id'] . "</td>";
        echo "<td>" . $row['name'] . "</td>";
        echo "<td>" . $row['marks'] . "</td>";
        echo "<td><a href='del.php?id=" . $row['id'] . "'>delete</a></td>";
        echo "<td><a href='upd.php?id=" . $row['id'] . "'>update</a></td>";
        echo "</tr>";
    }

}
echo "</table>";
echo "<br><a href='ins.php'><button type='button'>insert a new data</button></a>";
mysqli_close($con); 
?>
