/*
ArrayIndexOutOfBoundsException:

The prominent exception which you will see is ArrayIndexOutOfBoundsException. It occurs when the program tries to access the array beyond its size. As we know arrays have fixed sizes. So when you try to use an array beyond its size it throws this exception. Let's try to handle this exception.

Get an Array of size N and get an index, then print the Array[index]. If the index is greater or equal to the array size(N), then print the Exception.

Divide by zero exception:
When you try to divide any number by Zero it will throw ArithmeticException: / by Zero
Get two numbers Then print the quotient if the divisor is 0 then print the Exception.

NullPointerException:

Another prominent exception is NullPointerException. It occurs when you try to access a null value. Assign a null value to a string and obtain an index position and try to access it. Print the exception.
Input format :
The first line consists of the array size(N).

The second line consists of N integers separated by space.

The third line consists of the Index value to retrieve the array element.

The fourth line consists of two integers(Dividend and Divisor) separated by space.

The fifth line consists of an index value to get the character from the string.

Output format :
The first line consists of Array[Index] or ArrayIndexOutOfBoundException.

The second line consists of the result of division or ArithmeticException.

The third line consists of String(Which is assigned to null value).

The fourth line consists of NullPointerException.

Refer to the sample input and output for formatting specifications.
*/

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MainException2 {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            // Read array size
            int n = Integer.parseInt(br.readLine().trim());

            // Read array elements
            int[] arr = new int[n];
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            // Read index to access array
            int index = Integer.parseInt(br.readLine().trim());

            // Handle ArrayIndexOutOfBoundsException
            try {
                System.out.println(arr[index]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Array index out of bound.");
            }

            // Read dividend and divisor
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            // Handle ArithmeticException
            try {
                int result = a / b;
                System.out.println(result);
            } catch (ArithmeticException e) {
                System.out.println(e.toString());
            }

            // Read index for string (value not really used, just to follow input)
            int strIndex = Integer.parseInt(br.readLine().trim());

            // NullPointerException part
            String s = null;
            System.out.println(s);
            try {
                char c = s.charAt(strIndex); // this will throw NullPointerException
            } catch (NullPointerException e) {
                System.out.println(e.toString());
            }

        } catch (Exception e) {
            // Any unexpected exception
            System.out.println(e.toString());
        }
    }
}