class CheckArgument extends Exception {
    public CheckArgument(String msg) {
        super(msg);
    }
}

public class CheckArgumentDemo {
    static void check(String[] args) throws CheckArgument {
        if (args.length < 4)
            throw new CheckArgument("CheckArgument");
        int sum = 0;
        for (int i = 0; i < 4; i++) {
            int n = Integer.parseInt(args[i]);
            sum += n * n;
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {
        try {
            check(args);
        }
        catch (CheckArgument e) {
            System.out.println("Exception occurred - " + e.getMessage());
        }
    }
}

