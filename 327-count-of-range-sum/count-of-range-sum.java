class Solution {
    public int countRangeSum(int[] nums, int lower, int upper) {
        int n=nums.length;
        long[]pref=new long[n+1];
        for(int i=0;i<n;i++){
            pref[i+1]=(pref[i]+nums[i]);
        }
        long[]sorted=pref.clone();
        Arrays.sort(sorted);
        int m=0;
        for(int i=0;i<=n;i++){
            if(i==0||sorted[i]!=sorted[i-1]){
                sorted[m++]=sorted[i];
            }
        }
        long []uniq=Arrays.copyOf(sorted,m);
        Segment sg=new Segment(m);
        int cnt=0;
        for(long p:pref){
            int l=lowerBound(uniq,p-upper);
            int r=upperBound(uniq,p-lower);
            if(l<=r){
                cnt+=sg.query(1,0,m-1,l,r-1);
            }
            int idx=lowerBound(uniq,p);
            sg.update(1,0,m-1,idx);
        }
        return cnt;
    }
    public class Segment{
        int n;
        int[]tree;
        Segment(int n){
            this.n=n;
            this.tree=new int[4*n];
        }
        public void update(int node,int start,int end,int idx){
            if(start==end){
                tree[node]++;
                return;
            }
            int mid=start+(end-start)/2;
            if(idx<=mid){
                update(2*node,start,mid,idx);
            }
            else{
                update(2*node+1,mid+1,end,idx);
            }
            tree[node]=tree[2*node]+tree[2*node+1];
        }
        public int query(int node,int start,int end,int l,int r){
            if(r<start||end<l){
                return 0;
            }
            if(l<=start&&end<=r){
                return tree[node];
            }
            int mid=start+(end-start)/2;
            return query(2*node,start,mid,l,r)+query(2*node+1,mid+1,end,l,r);
        }
    }
    public int lowerBound(long[]nums,long target){
        int lo=0;
        int high=nums.length;
        while(lo<high){
            int mid=lo+(high-lo)/2;
            if(nums[mid]<target){
                lo=mid+1;
            }
            else{
                high=mid;
            }
        }
        return lo;
    }
    public int upperBound(long[]nums,long target){
        int lo=0;
        int high=nums.length;
        while(lo<high){
            int mid=lo+(high-lo)/2;
            if(nums[mid]<=target){
                lo=mid+1;
            }
            else{
                high=mid;
            }
        }
        return lo;
    }
}