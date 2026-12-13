class Calculator2{
int a=100;
int b=10;
int c;
void division(){
   c=a % b;
}
void display(){
System.out.println(c);
}
public static void main(String[] args){
Calculator2 c2=new Calculator2();
c2.division();
c2.display();
}
}

