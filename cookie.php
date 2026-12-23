<form action="" method="POST">

    username:<input type="text" name="username"><br><br>
    password:<input type="text" name="password"><br><br>
    submit:<input type="submit" name="submit" value="submit"><br><br>
</form>

<?php
if(isset($_POST['submit']))
{
        setcookie("login['username']",$_POST['username'],time()+3600);
        setcookie("login['password']",$_POST['password'],time()+3600);
        echo "<br>";
        echo "cookie values are set";
        echo "<br>";
        echo "refresh the page to show cookie values";
}
if(isset($_COOKIE['login']))
    {
        foreach($_COOKIE['login']as $key=>$value)
            {
                echo $key.":".$value."<br>";
            }
    }
        

?>                                                                 
