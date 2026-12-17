class student 
{
int rollno;
String name;
void displayDetails()
{
System.out.println("Roll Number:"+ rollno);
System.out.println("Name:"+ name);
}
public static void main(String args[])
{
student s1=new student();
s1.rollno=101;
s1.name="Rahul";
s1.displayDetails();
}
} 	