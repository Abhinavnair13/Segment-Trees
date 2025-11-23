public class SegmentTree {
    int[] tree;
    int n;
    public SegmentTree(int[] arr){
        n = arr.length;
        tree = new int[4*n];
        build(arr,0,0,n-1);
    }
    private void build(int[] arr, int rootNode, int l, int r){
        if(l==r){
            tree[rootNode] = arr[l];
        }else{
            int mid = (l+r)/2;
            build(arr,2*rootNode+1,l,mid);
            build(arr,2*rootNode+2,mid+1,r);
            tree[rootNode] = tree[2*rootNode+1] + tree[2*rootNode+2];

        }
    }
    public void update(int idx,int val, int rootNode, int l , int r){
        if (l==r){
            tree[rootNode] = val;
            return;
        }
        int mid = (l+r)/2;

        if (mid>=idx){
            update(idx,val,2*rootNode+1,l,mid);
        }else{
            update(idx,val, 2*rootNode+2,mid+1,r);
        }
        tree[rootNode] = tree[2*rootNode+1]+ tree[2*rootNode+2];
    }
    public void PrintTree(){
        System.out.println("Segment Tree : ");
        for (int val : tree){
            System.out.print(val + " ");
        }
        System.out.println();
    }
    public int rangeSum(int queryStart , int queryEnd,int rootNode, int l , int r){
        //out of bounds
        if(l>queryEnd || r<queryStart){
            return 0;
        } else if (l>=queryStart && r<=queryEnd) { //Total overlap
            return tree[rootNode];
        } else {// (split range)
            int mid = (l+r)/2;
            return rangeSum(queryStart,queryEnd,2*rootNode+1,l,mid) + rangeSum(queryStart,queryEnd,2*rootNode+2,mid+1,r);
        }

    }
}


