class Add
{
int a,b,c;

void add()
{
a=56;
b=45;
c=a+b;
System.out.println("addition: "+c);
}
}


class Sub extends Add
{
int a,b,c;

void sub()
{
a=56;
b=45;
c=a-b;
System.out.println("Subtraction: "+c);
}
}

class Div extends Add
{
int a,b,c;

void div()
{
a=56;
b=45;
c=a/b;
System.out.println("Division: "+c);
}
}






class Hier
{
public static void main(String a[])
{
Div obj=new Div();
obj.add();
obj.div();

Sub obj2=new Sub();
obj2.add();
obj2.sub();

}

}