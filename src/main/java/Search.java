import java.util.*;
public class Search {

    private static boolean sequentialSearch(int[] array, int target) {
        for (int num : array) {
            if (num == target) return true;
        }
        return false;
    }
    private static boolean binarySearch1(int[] array, int target, int left, int right) {
        if (left > right) return false;
        int mid = left + (right - left) / 2;
        if (array[mid] == target) return true;
        if (target> array[mid]) return binarySearch1(array, target, mid + 1, right);
        return binarySearch1(array, target, left, mid - 1);
    }
    private static boolean binarySearch2(int[] array,int target){
        int left=0;
        int right=array.length-1;
        while(left<=right){
            int mid = left + (right - left) / 2;
            if (array[mid] == target) return true;
            else if (target> array[mid]) left=mid+1;
            else right=mid-1;
        }
        return false;
    }
    public static HashSet<Integer> create(int ar[]){
        HashSet<Integer> set=new HashSet<>();
        for(int num:ar){
            set.add(num);
        }
        return set;
    }
    public static void main(String[] args) {
        int[] ar = {4,2,7,1,9,3,5};
        int target=7;
        System.out.printf("Search for %d=%b\n",target,sequentialSearch(ar,target));

        Arrays.sort(ar);
        System.out.printf("Search for %d=%b\n",target,binarySearch1(ar,target,0,ar.length-1));
        System.out.printf("Search for %d=%b\n",target,binarySearch2(ar,target));

        HashSet<Integer> set=create(ar);
        System.out.printf("Search for %d=%b\n",target,set.contains(target));
    }

}
