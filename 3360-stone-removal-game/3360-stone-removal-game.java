class Solution {
    public boolean canAliceWin(int n) {
        boolean state=false;

        for(int i=10 ; i>0 ; i--){

            n=n-i;


            if(n>=0){
                state=!state;
            }
        }

        return state;
    }
}