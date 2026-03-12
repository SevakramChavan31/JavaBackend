package String;

class PalindromeCheck {
    public static void main(String[] args) {
        String str = "Seva";
        StringBuilder sb = new StringBuilder(str);
        sb.reverse();
        String revString =sb.toString();

        if(revString.equals(str)){
            System.out.println("String is palindrome");
        }

    else {
        System.out.println("Not Palindrome");
    }

    }
}