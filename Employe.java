class Employe{
String name;
int id;
int salary;
String department;
Employe(String n,int i,int s,String d){
name=n;
id=i;
salary=s;
department=d;
}
void display(){
System.out.println("name="+name);
System.out.println("id="+id);
System.out.println("salary="+salary);
System.out.println("department="+department);
}
public static void main(String[] args){
Employe e1=new Employe("Bharath",101,20000,"cse");
Employe e2=new Employe("Alice",102,10000,"ece");
e1.display();
e2.display();
}
}





