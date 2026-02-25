import java.util.Scanner;

public class cau2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap so luong mang :");
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        int left = 0, right = n- 1;
        boolean isPalindrome = true;

        while (left < right) {
            if (arr[left] != arr[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        if(isPalindrome){
            System.out.println("mang doi xung");
        }else {
            System.out.println("mang ko doi xung");
        }

        int count1=1;
        int count2=0;
        int flag=0;
        for(int i=0;i<n;i++){
            for(int j=n-1;j>i;j--){
                if(arr[i] ==arr[j]){
                    count1++;
                }
            }

            if(count1>count2){
                count2=count1;
                flag=arr[i];
            }
            count1=1;
        }
        System.out.print("so xuat hien nhieu nhat la :" + flag);

        System.out.print("so lan xuat hien la :" + count2);
    }
}