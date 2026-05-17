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




class CalDemo
{
public static void main(String a[])
{
Sub obj=new Sub();
obj.add();
obj.sub();

}

}