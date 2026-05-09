
class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, Set<Character>> rows = new HashMap<>();
        Map<Integer, Set<Character>> columns = new HashMap<>();
        Map<String, Set<Character>> square = new HashMap<>();
        for(Integer r=0;r<board.length;r++){
            for(Integer c=0;c<board.length;c++){
                Character cur = board[r][c];
                String s = r/3+""+c/3;
                if(cur!='.'){
                    if((rows.get(r)!=null && rows.get(r).contains(cur)) || (columns.get(c)!=null && columns.get(c).contains(cur))|| (square.get(s)!=null && square.get(s).contains(cur))){
                        return false;
                    }
                    if(rows.get(r)==null) {
                        HashSet<Character> t = new HashSet<>();
                        t.add(cur);
                        rows.put(r,t);
                    }else{
                        rows.get(r).add(cur);
                    }
                    if(columns.get(c)==null) {
                        HashSet<Character> t = new HashSet<>();
                        t.add(cur);
                        columns.put(c,t);
                    }else{
                        columns.get(c).add(cur);
                    }
                    if(square.get(s)==null) {
                        HashSet<Character> t = new HashSet<>();
                        t.add(cur);
                        square.put(s,t);
                    }else{
                        square.get(s).add(cur);
                    }
                }
                
            
            }
        }
        return true;
    }
}
