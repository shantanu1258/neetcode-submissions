class Solution {

    public String encode(List<String> strs) {
        StringBuilder encoded = new StringBuilder("");
        for (int i=0;i<strs.size();i++){
            encoded.append(strs.get(i));
            encoded.append("-");
        }
        return encoded.toString();
    }

    public List<String> decode(String str) {
        List<String> decoded = new ArrayList<String>();
        if(str.length() == 0){
            return decoded;
        }
        StringBuilder current = new StringBuilder("");
        for (int i=0; i<str.length();i++){
            char c = str.charAt(i);
            if(c=='-'){
                decoded.add(current.toString());
                current = new StringBuilder("");
            }
            else{
                current.append(c);
            }
        }
        return decoded;
    }
}
