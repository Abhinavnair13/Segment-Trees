import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    int[] arr = {1, 2, 3, 4};
    int n = arr.length;
    SegmentTree st= new SegmentTree(arr);
    int sum = st.rangeSum(1,4,0,0,n-1);
        System.out.println(sum);
    st.PrintTree();
    st.update(1,6,0,0,n-1);
    st.PrintTree();
    }
}