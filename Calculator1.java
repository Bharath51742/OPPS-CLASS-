class Calculator1{
int a=10;
int b=20;
int c;
void multiply(){
   c=a * b;
}
void display(){
System.out.println(c);
}
public static void main(String[] args){
Calculator1 c1=new Calculator1();
c1.multiply();
c1.display();
}
}

