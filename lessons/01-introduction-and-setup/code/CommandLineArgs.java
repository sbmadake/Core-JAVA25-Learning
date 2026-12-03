public class CommandLineArgs {
    public static void main(String[] args) {
        System.out.println("Number of arguments: " + args.length);
        for (String a : args) {
            System.out.println("arg: " + a);
        }
    }
}
