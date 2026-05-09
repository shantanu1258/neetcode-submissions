class Solution {

    public boolean isValidSudoku(char[][] board) {
        // checking valid rows
        int row1count =0, column1count=0, square1count=0;
        int row2count =0, column2count=0, square2count=0;
        int row3count =0, column3count=0, square3count=0;
        int row4count =0, column4count=0, square4count=0;
        int row5count =0, column5count=0, square5count=0;
        int row6count =0, column6count=0, square6count=0;
        int row7count =0, column7count=0, square7count=0;
        int row8count =0, column8count=0, square8count=0;
        int row9count =0, column9count=0, square9count=0;
        Set<Character> column1 = new HashSet<>();
        Set<Character> column2 = new HashSet<>();
        Set<Character> column3 = new HashSet<>();
        Set<Character> column4 = new HashSet<>();
        Set<Character> column5 = new HashSet<>();
        Set<Character> column6 = new HashSet<>();
        Set<Character> column7 = new HashSet<>();
        Set<Character> column8 = new HashSet<>();
        Set<Character> column9 = new HashSet<>();
        Set<Character> square1 = new HashSet<>();
        Set<Character> square2 = new HashSet<>();
        Set<Character> square3 = new HashSet<>();
        Set<Character> square4 = new HashSet<>();
        Set<Character> square5 = new HashSet<>();
        Set<Character> square6 = new HashSet<>();
        Set<Character> square7 = new HashSet<>();
        Set<Character> square8 = new HashSet<>();
        Set<Character> square9 = new HashSet<>();
        Set<Character> row1 = new HashSet<>();
        Set<Character> row2 = new HashSet<>();
        Set<Character> row3 = new HashSet<>();
        Set<Character> row4 = new HashSet<>();
        Set<Character> row5 = new HashSet<>();
        Set<Character> row6 = new HashSet<>();
        Set<Character> row7 = new HashSet<>();
        Set<Character> row8 = new HashSet<>();
        Set<Character> row9 = new HashSet<>();



        
        for (int i=0;i<9;i++){
            for (int j=0;j<9;j++){
                Character current = Character.valueOf(board[i][j]);
                if(current!='.'){
                    //rows with squre
                    if(i==0){
                        row1count+=1;
                        row1.add(current);
                        if(j<3){
                            square1count+=1;
                            square1.add(current);
                        }
                        if(j>=3&j<6){
                            square2count+=1;
                            square2.add(current);
                        }
                        if(j>=6){
                            square3count+=1;
                            square3.add(current);
                        }
                    }
                    if(i==1){
                        row2count+=1;
                        row2.add(current);
                         if(j<3){
                            square1count+=1;
                            square1.add(current);
                        }
                        if(j>=3&j<6){
                            square2count+=1;
                            square2.add(current);
                        }
                        if(j>=6){
                            square3count+=1;
                            square3.add(current);
                        }
                    }
                    if(i==2){
                        row3count+=1;
                        row3.add(current);
                         if(j<3){
                            square1count+=1;
                            square1.add(current);
                        }
                        if(j>=3&j<6){
                            square2count+=1;
                            square2.add(current);
                        }
                        if(j>=6){
                            square3count+=1;
                            square3.add(current);
                        }
                    }
                    if(i==3){
                        row4count+=1;
                        row4.add(current);
                         if(j<3){
                            square4count+=1;
                            square4.add(current);
                        }
                        if(j>=3&j<6){
                            square5count+=1;
                            square5.add(current);
                        }
                        if(j>=6){
                            square6count+=1;
                            square6.add(current);
                        }
                    }
                    if(i==4){
                        row5count+=1;
                        row5.add(current);
                         if(j<3){
                            square4count+=1;
                            square4.add(current);
                        }
                        if(j>=3&j<6){
                            square5count+=1;
                            square5.add(current);
                        }
                        if(j>=6){
                            square6count+=1;
                            square6.add(current);
                        }
                    }
                    if(i==5){
                        row6count+=1;
                        row6.add(current);
                         if(j<3){
                            square4count+=1;
                            square4.add(current);
                        }
                        if(j>=3&j<6){
                            square5count+=1;
                            square5.add(current);
                        }
                        if(j>=6){
                            square6count+=1;
                            square6.add(current);
                        }
                    }
                    if(i==6){
                        row7count+=1;
                        row7.add(current);
                         if(j<3){
                            square7count+=1;
                            square7.add(current);
                        }
                        if(j>=3&j<6){
                            square8count+=1;
                            square8.add(current);
                        }
                        if(j>=6){
                            square9count+=1;
                            square9.add(current);
                        }
                    }
                    if(i==7){
                        row8count+=1;
                        row8.add(current);
                         if(j<3){
                            square7count+=1;
                            square7.add(current);
                        }
                        if(j>=3&j<6){
                            square8count+=1;
                            square8.add(current);
                        }
                        if(j>=6){
                            square9count+=1;
                            square9.add(current);
                        }
                    }
                    if(i==8){
                        row9count+=1;
                        row9.add(current);
                         if(j<3){
                            square7count+=1;
                            square7.add(current);
                        }
                        if(j>=3&j<6){
                            square8count+=1;
                            square8.add(current);
                        }
                        if(j>=6){
                            square9count+=1;
                            square9.add(current);
                        }
                    }
                    //columns
                    if(j==0){
                        column1count+=1;
                        column1.add(current);
                    }
                    if(j==1){
                        column2count+=1;
                        column2.add(current);
                    }
                    if(j==2){
                        column3count+=1;
                        column3.add(current);
                    }
                    if(j==3){
                        column4count+=1;
                        column4.add(current);
                    }
                    if(j==4){
                        column5count+=1;
                        column5.add(current);
                    }
                    if(j==5){
                        column6count+=1;
                        column6.add(current);
                    }
                    if(j==6){
                        column7count+=1;
                        column7.add(current);
                    }
                    if(j==7){
                        column8count+=1;
                        column8.add(current);
                    }
                    if(j==8){
                        column9count+=1;
                        column9.add(current);
                    }
                }
            }
        }
        if(row1.size()!=row1count){
            return false;
        }
        if(row2.size()!=row2count){
            return false;
        }
        if(row3.size()!=row3count){
            return false;
        }
        if(row4.size()!=row4count){
            return false;
        }
        if(row5.size()!=row5count){
            return false;
        }
        if(row6.size()!=row6count){
            return false;
        }
        if(row7.size()!=row7count){
            return false;
        }
        if(row8.size()!=row8count){
            return false;
        }
        if(row9.size()!=row9count){
            return false;
        }
        if(column1.size()!=column1count){
            return false;
        }
        if(column2.size()!=column2count){
            return false;
        }
        if(column3.size()!=column3count){
            return false;
        }
        if(column4.size()!=column4count){
            return false;
        }
        if(column5.size()!=column5count){
            return false;
        }
        if(column6.size()!=column6count){
            return false;
        }
        if(column7.size()!=column7count){
            return false;
        }
        if(column8.size()!=column8count){
            return false;
        }
        if(column9.size()!=column9count){
            return false;
        }
        if(square1.size()!=square1count){
            return false;
        }
        if(square2.size()!=square2count){
            return false;
        }
        if(square3.size()!=square3count){
            return false;
        }
        if(square4.size()!=square4count){
            return false;
        }
        if(square5.size()!=square5count){
            return false;
        }
        if(square6.size()!=square6count){
            return false;
        }
        if(square7.size()!=square7count){
            return false;
        }
        if(square8.size()!=square8count){
            return false;
        }
        if(square9.size()!=square9count){
            return false;
        }

        return true;
    }
}
