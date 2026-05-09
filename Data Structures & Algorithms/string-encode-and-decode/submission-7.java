class Solution {

    public String encode(List<String> strs) {
        String encoded = "";
        for (int i=0;i<strs.size();i++){
            encoded += strs.get(i)+"-";
        }
        return encoded;
    }

    public List<String> decode(String str) {
        System.out.println(str);
        List<String> decoded = new ArrayList<String>();
        if(str.length() == 0){
            return decoded;
        }
        String current = "";
        for (int i=0; i<str.length();i++){
            char c = str.charAt(i);
            if(c=='-'){
                decoded.add(current);
                current = "";
            }
            else{
                current +=c;
            }
        }
        return decoded;
    }
}
