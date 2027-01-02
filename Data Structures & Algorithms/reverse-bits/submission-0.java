class Solution {
    public int reverseBits(int n) {
        int res = 0;
        for(int i=0; i<32; i++){
            //extract last bit
            int lastBit = n&1;

            //make space in res so we can insert that extracted bit
            res = res << 1;

            //add the bit to res
            res = res | lastBit;

            //discard lastbit/ processed bit
            n = n>>>1;
        }
        return res;
    }
}