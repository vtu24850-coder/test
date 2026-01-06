class Factorial{

void factorial(){
int fact=1;
for(int i=2;i<=3;i++){
 fact=fact*i;
}
System.out.println("factorial without return without arg: " +fact);
}

int getfact(){
int fact=1;
for(int i=2;i<=8;i++){
 fact=fact*i;
}
return fact;
}

void Fact(int n){
int fact=1;
for(int i=2;i<=n;i++){
 fact=fact*i;
}
System.out.println("Factorial without return with arg: "+fact);
}

int Factorial(int n){
int fact=1;
for(int i=2;i<=n;i++){
 fact=fact*i;
}
return fact;
}

public static void main(String args[]){
Factorial f=new Factorial();
f.factorial();
int num=f.getfact();
System.out.println("Factorial with return without arg: "+num);
f.Fact(5);
int number=f.Factorial(7);
System.out.println("Factorial with return without arg: "+number);
}
}
