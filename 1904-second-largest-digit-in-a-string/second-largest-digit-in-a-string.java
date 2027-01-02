class Solution {
    public int secondHighest(String s) {
        Set<Integer> d=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='0'&&c<='9') d.add(c-'0');
        }
        if(d.size()<2) return -1;
        List<Integer> ls=new ArrayList<>(d);
        Collections.sort(ls);
        return ls.get(ls.size()-2);
    }
}