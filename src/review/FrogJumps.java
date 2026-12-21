package review;

/**
 * O Frog ξεκιναει απο ενα σημειο χ και θελει να φτασει σε ενα σημειο y.
 * Ο frog μπορει να πηδηξει jump μηκος jmp.
 */
public class FrogJumps {
    public static void main(String[] args) {

    }
  /**
     * Υπολογιζει τον αριθμο των πηδηματων που χρειαζεται ο frog για να φτασει απο το start στο end
     * με μηκος πηδηματος jump.
     * @param start Το σημειο εκκινησης του frog
     * @param end Το σημειο που θελει να φτασει ο frog
     * @param jump Το μηκος του πηδηματος του frog
     * @return Ο αριθμος των πηδηματων που χρειαζεται ο frog για να φτασει απο το start στο end
     */
    public static int getFrogJumpsLinear(int start, int end, int jump) {
        int jumps = 0;
        while (start < end) {
            start += jump;
            jumps++;
        }
        return jumps;
    }

    /**
     * Υπολογιζει τον αριθμο των πηδηματων που χρειαζεται ο frog για να φτασει απο το start στο end
     * με μηκος πηδηματος jump.
     * @param start Το σημειο εκκινησης του frog
     * @param end Το σημειο που θελει να φτασει ο frog
     * @param jump Το μηκος του πηδηματος του frog
     * @return Ο αριθμος των πηδηματων που χρειαζεται ο frog για να φτασει απο το start στο end
     */
    public static int getFrogJumps(int start, int end, int jump) {
      return (int) Math.ceil((double) (end - start) / jump);
    }
}

