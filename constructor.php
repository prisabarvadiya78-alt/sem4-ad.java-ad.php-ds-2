<?php
class login
{
    public $uname;
    public $pwd;

    public function __construct($u, $p)
    {
        echo $this->uname = $u;
        echo $this->pwd = $p;
    }

    public function __destruct()
    {
        echo "username is not set " . $this->uname;
    }
}

$l = new login("prisa", "1");

unset($l);

echo "end";
?>