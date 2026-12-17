class c3
{
int a=12;
public void show()
{
System.out.println("IN c3");
}
}
class class2
{
public static void main(String args[])
{
c3 c=new c3();
System.out.println(c.a);
c.show();
}
}