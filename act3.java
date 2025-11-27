public class act3 {
    public static void main(String[] args) {


        String first = "Robotics is the future";
        String second = "AI will change the world";

        System.out.println(first);
        System.out.println(second);


        String combined = first + " and " + second;
        
        System.out.println("Combined: " + combined);

        String upper = combined.toUpperCase();
        System.out.println("Uppercase: " + upper);

        System.out.println("Length of combined string: " + combined.length());
        System.out.println("Lowercase: " + combined.toLowerCase());
        System.out.println("Contains: " + combined.contains("Robo"));
        System.out.println("Character at index 5: " + combined.charAt(5));
        System.out.println("Index of 'the': " + combined.indexOf("the"));
    }
}
    
