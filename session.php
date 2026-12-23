<form action="" method="POST">
    
   username:<input type="text" name="username"><br><br>
    password:<input type="text" name="password"><br><br>
    submit:<input type="submit" name="submit" value="submit"><br><br>
</form>


<?php
session_start();
echo session_id();
echo "<br>";
if(isset($_POST['submit']))

{
   $_SESSION['username'] = $_POST['username'];
   $_SESSION['password']  = $_POST['password'];
echo "This are session variable";
echo "<br><br>";
print_r($_SESSION);
echo "<br>";

echo "After reset the session variable";
echo "<br><br>";
unset($_SESSION['username']);
print_r($_SESSION);
session_destroy();

}
?>