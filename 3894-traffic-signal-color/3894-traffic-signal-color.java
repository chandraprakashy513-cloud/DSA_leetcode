class Solution {
    public String trafficSignal(int timer) {
        String arr[]={"Green","Orange","Red","Invalid"};
        if(timer==0) return arr[0];
        else if(timer==30) return arr[1];
        else if(timer > 30 && timer <= 90) return arr[2];
        else return arr[3];
    }
}