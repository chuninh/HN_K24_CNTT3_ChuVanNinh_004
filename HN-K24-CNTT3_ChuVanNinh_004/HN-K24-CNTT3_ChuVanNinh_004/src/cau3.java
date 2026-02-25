import java.util.Scanner;

public class cau3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("nhap so luong mang :");
        int n = Integer.parseInt(sc.nextLine());
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("arr[" + i + "] = ");
            arr[i] = Integer.parseInt(sc.nextLine());
        }

        System.out.print("so ban muon tim la :");
        int k = Integer.parseInt(sc.nextLine());
        boolean flag=true;
        for(int i=0;i<n;i++){
            for (int j=n-1;j>i;j--){
                if(arr[i] + arr[j] ==k){
                    System.out.print("cap so tin dc la :"+arr[i] + " va " + arr[j]);
                    flag = false;
                }
            }
        }
        if(flag){
            System.out.print("ko ton tai cap nao");
        }
    }
}
