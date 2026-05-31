package BitManipulation;

import java.util.Arrays;

public class BitManipulationBasics {
    public static void main(String[] args) {
//        System.out.println(decimalToBinary(13));
//        System.out.println(stringToBinary("1101"));

//        int a = 5, b=6;
//        System.out.println(Arrays.toString(swapTwoNumbs(a,b)));

//        int n = 6;
//        int i= 1;
//        System.out.println(checkIthBit(n, i));

//        System.out.println(setIthBit(13, 1));

//        System.out.println(clearIthBit(13,2));

//        System.out.println(toggleIthBit(13,3));
//        System.out.println(removeLastSetBit(32));
//        System.out.println(checkIfNumIsPowerOf2(6));

        System.out.println(countNoOfSetBits(13));
    }

    static String decimalToBinary(int n)
    {
        if(n==0) return "0";
        StringBuilder ans = new StringBuilder();
        while(n>0)
        {
            ans.append(n%2);
            n = n/2;
        }
        return ans.reverse().toString();
    }

    static int stringToBinary(String s)
    {
        int pof2 = 1;
        int num = 0;
        for(int i=s.length()-1; i>=0; i--)
        {
            if(s.charAt(i) == '1')
            {
                num = num+ pof2;
            }
            pof2 *= 2;
        }
        return num;
    }

    static int[] swapTwoNumbs(int a, int b)
    {
        a = a^b;
        b = a^b;
        a = a^b;

        return new int[] {a,b};
    }

    static boolean checkIthBit(int n, int i)
    {
        //left shift approach
//        return ((n>>i)&1) !=0;
//        right shift approach
        return ( n&(1<<i) ) !=0;
    }
    static int setIthBit(int n, int i)
    {
        return n | (1<<i);
    }

    static int clearIthBit(int n, int i)
    {
        return n & ~(1<<i);
    }

    /*
    * eg:
    * 12=> 1100, i=1;
    * 1100^0010 => 1110
    * */
    static int toggleIthBit(int n, int i)
    {
        return (n^(1<<i));
    }

    /*
    * eg: 84 => 1010100
    * 83 => 1010011
    * i.e. flips the last set bit and the following bits.
    * */
    static int removeLastSetBit(int n)
    {
        return n&n-1;
    }

    //power of two in bit representation will have only one 1-bit on.
    static boolean checkIfNumIsPowerOf2(int n)
    {
        return (n&n-1) == 0;
    }
    /*
    * odd even check => n&1 if 1 is odd if 0 its even
    * divide by half = floor of n = n>>1;
    * */
    static int countNoOfSetBits(int n)
    {
        int c=0;
        while (n>0)
        {
            //same as n%2 == 1; if the last bit of n & 1 is 1 or 0 for odd or even check
            c+=n&1;
            //same as n = n/2
            n = n>>1;
        }
        return c;
    }

}

/* Notes:
 *| used to set
 * ^ to toggle
 * & to check
 * &~ to clear
 */

