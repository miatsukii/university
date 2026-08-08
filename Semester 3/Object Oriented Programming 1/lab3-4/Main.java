import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        GenomicSequence gs = new GenomicSequence (new StringBuilder("ATGCTACGTA"));

        System.out.println("Original Sequence: " + gs.getSq());

        System.out.println("Find Fragment 'CTAC': " + gs.findFragment("CTAC"));

        System.out.println("Reverse Complement: " + gs.getReverseComplement());

        String[] composition = gs.calculateBaseComposition();
        System.out.println("Base Composition: A=" + Arrays.toString(composition));

        gs.insertSubsequence("CAT", 4);
        System.out.println("After Insertion: " + gs.getSq());

        gs.mutateBase(2, 'A');
        System.out.println("After Mutation: " + gs.getSq());
        
        gs.compareSequences(new GenomicSequence(new StringBuilder("ATGCGACCTA")));
        System.out.println("Reverse Complement : " + gs.reverseSequence());
    }
}
