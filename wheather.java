public class wheather {
    public static void main(String[] args) {
        String whe = "Wheather: ";
        System.out.println("wheather details:" + whe.indexOf("e"));
        System.out.println("find vowel in wheather " + whe.charAt(2));

        if (whe.contains("a")) {
            System.out.println("The string contains the letter 'a'.");
        } else {
            System.out.println("The string does not contain the letter 'a'.");
        }
    }
}
