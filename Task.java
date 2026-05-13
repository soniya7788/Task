
public class Task {

	 public static void main(String args[])
	 {
		 int a = 4;
		 System.out.println(a + 9);   // 13
		 int i = 12 + a;   // i = 16
		 System.out.println((a /= 2));   // a = 2
		 a %= 4;   // a = 2
		 a++;   // a = 3
		 i++;   // i = 17
		 System.out.println(i %= 2);   // 1
		 i++;   // i = 2
		 System.out.println(a + i);   // 5
		 --a;   // a = 2
		 System.out.println(a += i);  // 4 // a = 4
		 a++;   // a = 5
		 --i;   // i = 1
		 System.out.println(a);   // 5
		 a += 45;   // a = 50
		 System.out.println(i);   // 1
		 System.out.println(a + 1);   // 51
		 a /= 2;   // a = 25
		 System.out.println(a);   // 25
	 }
	 }

OutPut: 
13
2
1
5
4
5
1
51
25
