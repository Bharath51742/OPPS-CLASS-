class Calculator{
int a=10;
int b=20;
int c;
void add(){
   c=a + b;
}
void display(){
System.out.println(c);
}
public static void main(String[] args){
Calculator c1=new Calculator();
c1.add();
c1.display();
}
}

