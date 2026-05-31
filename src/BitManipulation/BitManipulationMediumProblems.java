package BitManipulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BitManipulationMediumProblems {
    public static void main(String[] args) {
//        System.out.println(minBitFlipsToConvert(10,7));

//        int[] arr = {1,2,3};
//        System.out.println(powerSet(arr));

        int[] arr = {2,2,2,5,5,5,6,7,7,7};
        System.out.println(singleNumberII(arr));
    }
    static int minBitFlipsToConvert(int a, int b)
    {
        int c=0;
        int val = a^b;

        while (val>0)
        {
//            c+= val&1;
//            val = val>>1; or
            //keep removing the last bit and increase the counter.

            val &= val-1; // same as: val = val & (val-1);
            c++;
        }
        return c;
    }

    //tc: n*2^n
    //sc: n*2^n (n is the approx length of each subset.
    static List<List<Integer>> powerSet(int[] nums)
    {
        int n = nums.length;
        int sumsets = 1<<n; //i.e. 2^n;
        List<List<Integer>> answer = new ArrayList<>();

        //outer loop is to cover all subsets.
        for(int num=0; num<sumsets; num++)
        {
            List<Integer> temp = new ArrayList<>();
            //this is to iterate through all bits;
            for(int j=0; j<n; j++)
            {
                if((num&(1<<j)) !=0)
                {
                    temp.add(nums[j]);
                }
            }
            answer.add(temp);
        }

        return answer;
    }

    //return the only single number, the rest of the array has triplets.
    static int singleNumberII(int[] arr)
    {
        //extreme brute force is to use map and store frequencies and return the key with value 1
        //tc: O(n+m) n for array, m for map
        //sc: O(m) => m = n/3;

        //better approach 1:
        //intuition: count set bits at each position, and if c%3 !=0 then it means there's one bit
        //that belongs to that single element
        //tc: O(n*32) ; sc: O(1)
//        int n = arr.length;
//        int ans = 0;
//
//        for(int bit=0; bit<32; bit++)
//        {
//            int c=0;
//            for(int i=0; i<n; i++)
//            {
//                if((arr[i] & (1<<bit)) != 0  )
//                {
//                    c++;
//                }
//            }
//            if(c%3 ==1)
//            {
//                ans = ans | (1<<bit);
//            }
//        }
//        return ans;

        //better approach 2:
        //tc: O(n*Log(n) + n/3): slightly better than above, it's the same only if n=2^32;
        //sc: O(1)
        int n=arr.length;

        Arrays.sort(arr);

        for(int i=1; i<n; i+=3)
        {
            if(arr[i] != arr[i-1])
            {
                return arr[i-1];
            }
        }
        return arr[n-1];


    }
}
