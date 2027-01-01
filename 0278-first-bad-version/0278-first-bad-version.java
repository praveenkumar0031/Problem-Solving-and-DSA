/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int pre=1,last=n;
        while(pre<last){
           int cur=pre+(last-pre)/2;
            if(isBadVersion(cur))
                last=cur;
            else
                pre=cur+1;
        }
        return pre;
    }
}