import java.util.Scanner;

public class cau1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap 1 chuoi bat ky :");
        String input = sc.nextLine();
        if(input == ""){
            System.out.print("loi : ko nhap noi dung");
            return;
        }

        String clean = input.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        int left = 0, right = clean.length() - 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (clean.charAt(left) != clean.charAt(right)) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        if(isPalindrome){
            System.out.println("chuoi doi xung");
        }else {
            System.out.println("chuoi ko doi xung");
        }

    }
}
