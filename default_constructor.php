<?php
class student
{
    public $name;
    public $age;

    public function __construct($n = "unknown", $a = 18)
    {
        echo $this->name = $n;
        echo $this->age = $a;
    }
}

$s = new student();

$l = new student("prisa");

$n = new student("athmiya", 25);

$p=new student("",20);
?>