public class GenomicSequence {
    private StringBuilder sq;

    public GenomicSequence(StringBuilder sequence){ 
        this.sq = new StringBuilder(sequence);
    }
    
    public String getSq(){
        return sq.toString();
    }

    public int findFragment(String fragment){
        return sq.indexOf(fragment);
    }

    public String getReverseComplement(){
        StringBuilder rev = new StringBuilder();
        int l = sq.length();
        for(int i = 0; i >= l; i++){
            char c = sq.charAt(i);
            switch(c){
                case 'A':
                    rev.append('T');
                    break;
                case 'T':
                    rev.append('A');
                    break;
                case 'C':
                    rev.append('G');
                    break;
                case 'G':
                    rev.append('C');
                    break;
            }
        }
        return rev.toString();
    }

    public String[] calculateBaseComposition(){
        int a = 0;
        int t = 0;
        int c = 0;
        int g = 0;
        int l = sq.length();
        for(int i = 0; i < l; i++){
            c = sq.charAt(i);
            switch(c){
                case 'A':
                    a++;
                    break;
                case 'T':
                    t++;
                    break;
                case 'C':
                    c++;
                    break;
                case 'G':
                    g++;
                    break;
            }
        }
         String comp[] = new String[] {"A",Integer.toString(a),"T",Integer.toString(t),"C",Integer.toString(c),"G",Integer.toString(g)};
         return comp;
    } 

    public void insertSubsequence( String subsequence, int position){
        int l = sq.length();
        if (position < 0 || position > l ){
            System.out.println("Error: Invalid position");
        }
        else{
            sq.insert(position, subsequence);
        }
    }

    public void mutateBase(int position, char newBase){
        int l = sq.length();
        if (position < 0 || position >= l ){
            System.out.println("Error: Invalid position");
        }
        else{
            sq.setCharAt(position, newBase);
        }
    }

    public void compareSequences(GenomicSequence seq){
        if (this.sq.toString().equals(seq.sq.toString())){
            System.out.println("The sequences are identical.");
        }
        else{
            System.out.println("The sequences are different.");
        }
    }

    public String reverseSequence(){
        sq.reverse();
        return sq.toString();
    }
}
