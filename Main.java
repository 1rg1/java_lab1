//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//1. Write a Java program to print the sum (addition), multiply, subtract, divide and remainder of
//two numbers , takes two numbers as input
//Test Data:
//Input first number: 125
//Input second number: 24
//Expected Output :
//125 + 24 = 149
//125 - 24 = 101
//125 x 24 = 3000
//125 / 24 = 5
//125 mod 24 = 5

    Scanner sc = new Scanner(System.in);
   System.out.println("Input first number: ");
    int num1= sc.nextInt();
    System.out.println( "Input second number: ");
    int num2= sc.nextInt();
        System.out.println( num1+" + "+num2+ " = "+(num1+num2));
        System.out.println( num1+" - "+num2+ " = "+(num1-num2));
        System.out.println( num1+" X "+num2+ " = "+(num1*num2));
        System.out.println( num1+" / "+num2+ " = "+(num1/num2));
        System.out.println( num1+" mod "+num2+ " = "+(num1%num2));


//2. Write a Java program that takes a number as input and prints its multiplication table up to
//10.
//Test Data:
//Input a number: 8 Expected
//Output :
//8 x 1 = 8
//8 x 2 = 16
//8 x 3 = 24
//...
//8 x 10 = 80

    System.out.println("Input a number: ");
    int number= sc.nextInt();

    for(int i=1;i<=10;i++) {
        System.out.println( number+" X "+i+ " = "+(number*i));
    }


//3. Write a Java program to print the area and perimeter of a circle.

    System.out.println("Radius: ");
    double radius=sc.nextDouble();

    double perimeter=2*Math.PI* radius;
    double area=Math.PI*radius*radius ;

    System.out.println("Perimeter is: "+perimeter );
    System.out.println("Area is: "+area);

//4. Java program to find out the average of a set of integers
    System.out.println("Enter the count of numbers: ");
    int count= sc.nextInt();
    int sum=0;

    for(int i=1;i<=count;i++) {
        System.out.println("Enter an integer:  ");
        int num_ber= sc.nextInt();
        sum+=num_ber;
    }
    System.out.println("The average is: "+(sum/count));




//5. Write a Java program that accepts three integers as input, adds the first two integers
//together, and then determines whether the sum is equal to the third integer.


    System.out.println("Input the first number : ");
    int num_1= sc.nextInt();
    System.out.println("Input the second number : ");
    int num_2= sc.nextInt();
    System.out.println("Input the third number : ");
    int num_3= sc.nextInt();

if(num_1+num_2==num_3)
    System.out.println("The result is: true");
else
    System.out.println("The result is: false");



 //6. Write a Java program to reverse a word.
    System.out.println("Input a word: " );
    String word =sc.next();
    int len=word.length();
    String rev="";

    for(int i=len-1 ;i>=0;i--) {
       rev += word.charAt(i);
    }
    System.out.println("Reverse word: "+rev );


//7. Java program to check whether the given number is even or odd

    System.out.println("Enter a number: ");
    int number_= sc.nextInt();

    if (number_%2==0)
        System.out.println("The number is Even ");
    else
        System.out.println("The number is Odd ");


//8. Java program to convert the temperature in Centigrade to Fahrenheit

    System.out.println("Enter temperature in Centigrade:");
    double tem_c= sc.nextDouble();
    double tem_f= tem_c*1.8+32;

    System.out.println("Temperature in Fahrenheit is:"+tem_f);


//9. Write a Java program that takes a string and a number from the user,then prints the
//character in the given index.

    System.out.println("Input a string: ");
    String string =sc.next();
    System.out.println("Input a number: ");
    int nu_m= sc.nextInt();
    System.out.println(string.charAt(nu_m));


//10. Write a Java program to print the area and perimeter of a rectangle.

    System.out.print("Width = ");
    double width=sc.nextDouble();
    System.out.print("Height = ");
    double height=sc.nextDouble();

    double perimeter_=2*(height+ width);
    double area_=height*width;

    System.out.println("Area is: "+width +" * "+ height+" = "+area_);
    System.out.println("Perimeter is: "+"2*(" +width+ " + "+ height +") = " +perimeter_ );

//11. Write a Java program to compare two numbers.


    System.out.println("Input first integer: ");
    int integer1= sc.nextInt();
    System.out.println("Input second integer:");
    int integer2= sc.nextInt();

    if(integer1!=integer2)
        System.out.println(integer1+"!="+integer2);
    else
        System.out.println(integer1+"="+integer2);

    if(integer1>=integer2) {
        System.out.println(integer1 + ">" + integer2);
        System.out.println(integer1 + ">=" + integer2);
    }
    else {
        System.out.println(integer1 + "<" + integer2);
        System.out.println(integer1 + "<=" + integer2);
    }


//12.Write a Java program to convert seconds to hours, minutes and seconds.

    System.out.println("Input seconds: ");
    int secs = sc.nextInt();
    int hours = secs / 3600;
    int min = secs % 3600 / 60;
    int sec = secs % 60;
    System.out.printf("%02d:%02d:%02d", hours, min, sec);


//13.Write a Java program that accepts four integers from the user and prints equal if all
//four are equal, and not equal otherwise.

    System.out.println("Input first number: ");
    int nu_m1= sc.nextInt();
    System.out.println("Input second number: ");
    int nu_m2= sc.nextInt();
    System.out.println("Input third number: ");
    int nu_m3= sc.nextInt();
    System.out.println("Input forth number: ");
    int nu_m4= sc.nextInt();

if ( nu_m1==nu_m2 && nu_m1==nu_m3 && nu_m1==nu_m4)
    System.out.println("Numbers are equal! ");
else
    System.out.println("Numbers are not equal! ");


//14. Write a Java program that reads an integer and check whether it is negative, zero, or
//positive.

    System.out.println("Input a number: ");
    int numBer= sc.nextInt();
    if (numBer>0)
        System.out.println("Number is positive ");
    else if (numBer==0)
        System.out.println("Number is zero ");
    else
        System.out.println("Numbers negative ");


//15.Write a program to enter the numbers till the user wants and at the end it
//should display the count of positive, negative and zeros entered (End loop use -1 ,
//Don’t count -1).

    int num=1;
    int total=0;
    int con_p=0;
    int con_0=0;
    int con_n=0;
    for ( int i=0; num!=-1 ;i++){
        System.out.println("Enter the number or -1 to stop:");
        num= sc.nextInt();
        if (num>0) {
            con_p++;
            total += num;
        }
        else if(num==0)
            con_0++;
        else if(num==-1)
            break;
        else{
            con_n++;
            total += num;
        }
    }
    System.out.println(con_p+" positives");
    System.out.println(con_0+" zero");
    System.out.println(con_n+" negative");


//16. Write a program that prompts the user to input an integer and then outputs the
//number with the digits reversed.
//For example, if the input is 12345, the output should be 54321.

    System.out.println("Please input number: ");
    int num_Ber= sc.nextInt();
    //String num_converted= ""+num_Ber;  الطريقة صحيحة
    String num_converted= Integer.toString(num_Ber);
    int length= num_converted.length();
    for (int i=length-1; i>=0 ;i--) {
        System.out.print(num_converted.charAt(i));
    }


//17. Write a program to enter the numbers till the user wants and at the end the
//program should display the largest and smallest numbers entered.

    int n;
    System.out.println("Enter the numbers or -1 to stop:");
    n= sc.nextInt();
    int smallest=n;
    int largest=n;
        do{
        System.out.println("Enter the numbers or -1 to stop:");
        n= sc.nextInt();
        if (n==-1)
            break;
        else if (n<smallest)
            smallest = n;
        else if (n>largest)
            largest = n;
    } while(n!=-1);
        
    System.out.println("the large number : "+largest);
    System.out.println("the small number : "+smallest);


//18. Determine and print the number of times the character ‘a’ appears in the input
//entered by the user.
    System.out.println("Enter string: "); sc.nextLine();
    String str = sc.nextLine();
    int l_en= str.length();
    int c_ou_nt=0;

   for (int i=0;i <l_en;i++)
    if(str.charAt(i)=='a')
       c_ou_nt++;
   System.out.println("Number of a's: "+c_ou_nt);


}