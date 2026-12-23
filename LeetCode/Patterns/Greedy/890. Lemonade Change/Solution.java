class Solution {
    public boolean lemonadeChange(int[] bills) {
        int fcount=0;
        int tcount=0;
        int ecount=0;
        if(bills[0]==10||bills[0]==20){
            return false;
        }
        else if(bills[1]==20){
            return false;
        }
        else{
            for(int i=0;i<bills.length;i++){
                if(bills[i]==5){
                    fcount++;
                }
                else if(bills[i]==10){
                    if(fcount<=0){
                        return false;
                    }
                    else{
                        tcount++;
                        fcount--;
                    }
                }
                else if(bills[i]==20){
                    if(fcount>0&&tcount>0){
                        tcount--;
                        fcount--;
                        ecount++;
                    }
                    else if(fcount>=3){
                        fcount=fcount-3;
                    }
                    else{
                        return false;
                    }
                }
            }
        }
        return true;
    }
}