class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> li = new ArrayList<>();
        int[] fre = new int[101];
        Collections.sort(bulbs);
        fre[bulbs.get(0)]++;
        for(int i=1;i<bulbs.size();i++){
            if(bulbs.get(i)==bulbs.get(i-1)){
                fre[bulbs.get(i)]++;
            }else{
                fre[bulbs.get(i)]=1;
            }
            
        }
        for(int i=0;i<101;i++){
            if(fre[i]%2!=0){
                li.add(i);
            }
        }
        return li;
    }
}