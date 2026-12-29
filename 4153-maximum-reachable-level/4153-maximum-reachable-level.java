class Solution{
    public int maxLevel(int x, int fastRate, int slowRate, int t){
        int p=x,m=0,n;
        while(p<100){
            if(p<70){
                n=fastRate;
            }
            else{
                n=slowRate;
            }
            if((m+n)<=t){
                m+=n;
                p++;
            }
            else{
                break;
            }
        }
        return p;
    }
}