class Solution {
    public int kthDigit(long k) {
        if (k<=9){
            return (int) k;
        }
        k -=9;
        for (int d = 2; d <= 18; d++){

            long firstB = (long) Math.pow(10, d-2);
            long blockCount = 9L * (long) Math.pow(10, d-2);
            long blockLength = 10L * d;
            long blocksToSkip = (k-1) / blockLength;

            if (blocksToSkip >= blockCount) {
                k -= blockCount * blockLength;
                continue;
            }

            long b = firstB + blocksToSkip;
            long position = (k-1) % blockLength;
            long index = position / d;
            int digitIndex = (int) (position % d);
            long start = b * 10;
            long number;
            
        if(b % 2 ==0){
            number = start + index;
        } else{
            number = start + 9 - index;
        }
        String str = Long.toString(number);
        return str.charAt(digitIndex) - '0';
    }
        return -1;
    }
    
}
