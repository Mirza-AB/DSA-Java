package Recursion;

import java.sql.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RecursionSubsequence {
    public static void main(String[] args) {
        //
//        int[] arr = {3,1,2};
//        List<List<Integer>> subSets = powerSet(arr);

//        int[] arr = {1,2,1};
//        int k = 2;
//        List<List<Integer>> subSets = subSequencesWithSubK(arr, k);

//            if(subSets.isEmpty())
//            {
//                System.out.print("{}");
//            }
//            System.out.println(subSets);


//        System.out.println(checkSubSequencesWithSubK(arr,k));

//        System.out.println(countSubsequenceWithSumK(arr,k));

//        int[] arr = {1,2,1,2,1};
//        int k=4;
//
////        List<List<Integer>> combinations = combinationSum(arr, k);
//        List<List<Integer>> combinations = combinationSumII(arr, k);
//        for(List<Integer> combo : combinations)
//        {
//            System.out.println(combo);
//        }

//        int[] arr = {5,2,1};
//        System.out.println(subsetSum(arr));

//        int[] arr = {1,2,2};
//        System.out.println(findSubsets(arr));

        int[] arr = {1,2,3};
        System.out.println(allPermutations(arr));

    }

    //IMPORTANT SUB SEQUENCE PATTERN: Take and Do not take
    //TC: n(2^n)
    //SC: O(n) - as number of recursion steps in recursion tree == array's length;

    //generate sub sets
    private static List<List<Integer>> powerSet(int[] arr)
    {
        List<List<Integer>> answer = new ArrayList<>();
        generateSubsets(0, arr, new ArrayList<>(), answer);

        return answer;
    }

    //helper: generate sub sets
    private static void generateSubsets(int i, int[] arr, List<Integer> current, List<List<Integer>>results)
    {
        int n=arr.length;

        //base case
        if(i == n)
        {
            results.add(new ArrayList<>(current));
            return;
        }

        //TAKE: add ith element from arr to current before doing down the recursion tree
        current.add(arr[i]);
        generateSubsets(i+1, arr, current, results);


        //do NOT TAKE: remove the ith element before moving down the recursion tree
        current.removeLast();
        generateSubsets(i+1, arr, current, results);

    }

    //generate all sub sets with sum k
    private static List<List<Integer>> subSequencesWithSubK(int[] arr, int k)
    {
        List<List<Integer>> ans = new ArrayList<>();

        helperSubSequencesWithSubK(0, arr, 0, k, new ArrayList<>(), ans);

        return ans;
    }

    //helper: generate all sub sets with sum k
    private static void helperSubSequencesWithSubK(int i, int[] arr, int sum, int k, List<Integer> current, List<List<Integer>> ans)
    {
        if(i == arr.length)
        {
            if(sum==k)
            {
                ans.add(new ArrayList<>(current));
            }
            return;
        }

        current.add(arr[i]);
        sum+=arr[i];
        helperSubSequencesWithSubK(i+1, arr, sum, k, current, ans);


        current.removeLast();
        sum-=arr[i];
        helperSubSequencesWithSubK(i+1, arr, sum, k, current, ans);
    }

    //check is subsequence with sum k exists or return only one subsequence with sum == k
    private static List<List<Integer>> checkSubSequencesWithSubK(int[] arr, int k)
    {
        List<List<Integer>> ans = new ArrayList<>();

        System.out.println(helperCheckSubSequencesWithSubK(0, arr, 0, k, new ArrayList<>(), ans));

        return ans;
    }

    //helper: check is subsequence with sum k exists or return only one subsequence with sum == k
    private static boolean helperCheckSubSequencesWithSubK(int i, int[] arr, int sum, int k, List<Integer> current, List<List<Integer>> ans)
    {
        if(i == arr.length)
        {
            //if satisfied that particular child recursion return true or false.
            if(sum==k)
            {
                ans.add(new ArrayList<>(current));
                return true;
            }
            return false;
        }

        current.add(arr[i]);
        sum+=arr[i];

        //if in the recursion tree any of the sub-recursions returns true, it climbs the tree to the top by
        //returning true and exits the method with true.
        if(helperCheckSubSequencesWithSubK(i+1, arr, sum, k, current, ans))
        {
            return true;
        }


        current.removeLast();
        sum-=arr[i];
        if(helperCheckSubSequencesWithSubK(i+1, arr, sum, k, current, ans))
        {
            return true;
        }

        return false;
    }

    //count of subsequent sum == k
    private static int countSubsequenceWithSumK(int[] arr, int k)
    {
        return helperCountSubsequenceWithSumK(0, 0, k, arr);
    }

    private static int helperCountSubsequenceWithSumK(int i, int sum, int k, int[] arr)
    {
        if(i==arr.length)
        {
            if(sum==k)
            {
                return 1;
            }
            else return 0;
        }

        //take
        sum+=arr[i];
        int left = helperCountSubsequenceWithSumK(i+1, sum, k, arr);
        sum-=arr[i];

        // do not take
        int right = helperCountSubsequenceWithSumK(i+1, sum, k, arr);

        return left+right;

    }

    //SUBSEQUENCE PROBLEMS

    //combination sum, eg: arr=[2,3,6,7] target=7. An array element can be picked more than once, eg.: (2,2,3), sum=7;
    private static List<List<Integer>> combinationSum(int[] arr, int k)
    {
        List<List<Integer>> answer = new ArrayList<>();
        helperCombinationSum(0, new ArrayList<>(), answer, arr, k);

        return answer;
    }

    private static void helperCombinationSum(int i, List<Integer> current,List<List<Integer>> answer, int[] arr, int k)
    {
        if(i == arr.length)
        {
            if(k==0)
            {
                answer.add(new ArrayList<>(current));
            }
           return;
        }

        if(arr[i]<=k)
        {
            current.add(arr[i]);
            k -= arr[i];
            helperCombinationSum(i, current, answer, arr, k);
            k += arr[i];
            current.removeLast();
        }

        helperCombinationSum(i+1, current, answer, arr, k);

    }

    //SUBSEQUENCE PATTERN: for avoiding duplicates when the given input has duplicates.
    private static List<List<Integer>> combinationSumII(int[] arr, int k)
    {
        //brute force: same as combinationSum problem, just have to take hasSet instead of List
        //and for take and not take both its i+1
        List<List<Integer>> answer = new ArrayList<>();
        Arrays.sort(arr);
        helperCombinationSumII(0, k, arr, answer, new ArrayList<>());

        return answer;
    }

    private static void helperCombinationSumII(int index, int k, int[] arr, List<List<Integer>> answer, List<Integer> current)
    {
        //base case
        if(k==0)
        {
            answer.add(new ArrayList<>(current));
            return;
        }

        //at the given current recursion step (index) it loops till arr.length-1 to make sure the
        //horizontal recursion takes place, and when base case target == 0 is never executed and we run
        //out of array elements the loop breaks and vertical recursion stops.
        for(int i=index; i<arr.length; i++)
        {
            //before making the sibling recursion checking if the existing sibling already has the value
            //to avoid duplicates.
            //arr[i] == arr[i-1] avoids duplicates on same sibling level
            //i>index allows to take duplicates horizontally for a given i;
            if(i>index && arr[i] == arr[i-1]) continue;

            //this is for optimization to break out early when the arr[i] is greater than k as the array is sorted.
            if(arr[i]>k) break;

            //going deep into recursion tree after all checks.
            current.add(arr[i]);
            helperCombinationSumII(i+1, k-arr[i], arr, answer, current);
            current.removeLast();
        }
    }

    //return a list of sum of all subsets including empty set
    private static List<Integer> subsetSum(int[] arr)
    {
        List<Integer> answer = new ArrayList<>();
        helperSubsetSum(0, arr, 0, answer);
        Collections.sort(answer);

        return answer;
    }

    private static void helperSubsetSum(int i, int[] arr, int sum, List<Integer> answer)
    {
        if(i==arr.length)
        {
            answer.add(sum);
            return;
        }
        //not take
        helperSubsetSum(i+1, arr, sum, answer);

        //take
        helperSubsetSum(i+1, arr, sum+arr[i], answer);
    }

    //input with duplicates, find unique subsets
    private static List<List<Integer>> findSubsets(int[] arr)
    {
        //tc: 2^n*n (2^n for sub set generation, n for adding current to answers
        //sc: 2^n*k (no. of subsets 2^n and each of length of k on average
        //auxiliary space (for recursion tree depth) is O(n);
        List<List<Integer>> answers = new ArrayList<>();
        Arrays.sort(arr);

        helperFindSubsets(0, new ArrayList<>(), arr, answers);

        return answers;
    }

    private static void helperFindSubsets(int index, List<Integer> current, int[] arr, List<List<Integer>> answers)
    {
        answers.add(new ArrayList<>(current));
        for(int i = index; i<arr.length; i++)
        {
            if(i!=index && arr[i] == arr[i-1]) continue;

            current.add(arr[i]);
            helperFindSubsets(i+1, current, arr, answers);
            current.remove(current.size()-1);
        }
    }

    private static List<List<Integer>> allPermutations(int[] arr)
    {
        List<List<Integer>> ans = new ArrayList<>();
        boolean[] tracker = new boolean[arr.length];

        //tc: n! * n
        //sc: O(n) + O(n) - for map and current, but O(n) is auxiliary recursion space, O(n!) to return answer.
//        helperAllPermutations(arr, new ArrayList<>(), tracker, ans);

        //tc: n! * n
        //sc: O(1), but O(n) is auxiliary recursion space, O(n!) to return answer.
        helperAllPermutationsII(0, arr, ans);

        return ans;

    }

    private static void helperAllPermutations(int[] nums, List<Integer> current, boolean[] tracker, List<List<Integer>> ans)
    {
        if(current.size() == nums.length)
        {
            ans.add(new ArrayList<>(current));
            return;
        }

        for(int i=0; i<nums.length; i++)
        {
            if(!tracker[i])
            {
                current.add(nums[i]);
                tracker[i] = true;
                helperAllPermutations(nums, current, tracker, ans);
                current.remove(current.size()-1);
                tracker[i] = false;

            }
        }
    }

    private static void helperAllPermutationsII(int index, int[] arr, List<List<Integer>> answer)
    {
        if(index == arr.length)
        {   List<Integer> current = new ArrayList<>();
            for(int i:arr)
            {
                current.add(i);
            }
            answer.add(current);
            return;
        }

        for(int i = index; i<arr.length; i++)
        {
            swap(i, index, arr);
            helperAllPermutationsII(index+1, arr, answer);
            swap(i, index, arr);
        }
    }

    private static void swap(int i, int index, int[] arr)
    {
        int temp = arr[i];
        arr[i] = arr[index];
        arr[index] = temp;
    }

}
