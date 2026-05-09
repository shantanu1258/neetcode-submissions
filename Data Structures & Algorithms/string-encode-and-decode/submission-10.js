class Solution {
    /**
     * @param {string[]} strs
     * @returns {string}
     */
    encode(strs) {
        return strs.reduce((pv,cv)=>{
            return pv+ `${cv.length}#${cv}`
        },"")
      
    }

    /**
     * @param {string} str
     * @returns {string[]}
     */
    decode(str) {
        const decoded = [];
        if(str){
            let i = 0;
            while(i<str.length){
                let j =i;
                while(str[j]!=="#"){
                    j+=1;
                }
                const number = parseInt(str.substring(i,j));
                decoded.push(str.substring(j+1,j+1+number));
                i=j+1+number
            }
        }
        return decoded;
        
     
    }
}
