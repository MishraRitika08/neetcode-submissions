class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder("");
        for(int i=0;i<strs.size();i++){
            sb.append(strs.get(i));
            sb.append("1");
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> list = new ArrayList<>();
        int i=0;
        String curr = "";
        while(i<str.length()){
            if(str.charAt(i)=='1'){
                list.add(curr);
                curr="";
            }else{
                curr += str.charAt(i); 
            } 
            i++;
        }
        return list;
    }
}
