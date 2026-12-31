<?php
class emp
{
    public $name;
    public $salary;

    public function setdata($n, $s)
    {
        $this->name = $n;
        $this->salary = $s;
    }

    public function getdata()
    {
        echo $this->name;
        echo $this->salary;
    }
}

$e = new emp();
$e->setdata("prisa", "1");
$e->getdata();
?>