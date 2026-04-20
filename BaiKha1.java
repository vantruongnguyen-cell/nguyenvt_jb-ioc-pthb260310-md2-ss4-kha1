package BaiTapVeNha_Session4;

import java.util.Scanner;

public class BaiKha1 {
    static void main() {
        int[] numbers;
        numbers = new int[1000];
        System.out.println("Nhập số lượng phần tử của mảng: " );
        Scanner sc = new Scanner(System.in);
        int n;
        n = Integer.parseInt(sc.nextLine());
        System.out.println("Nhập các phần tử của mảng:");
        for(int i=0; i< n; i++){
            System.out.printf("Phần tử thứ %d: " ,i+1);
            numbers[i]= sc.nextInt();
        }
        boolean swapped;

        for(int i=0; i<n-1; i++){
            swapped = false;
            for(int j=0; j< n-1-i; j++){
                if(numbers[j] < numbers[j+1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                    swapped = true;
                }
            }
            if(!swapped)
                break;
        }
        System.out.println("Mảng sau khi sắp xếp giảm dần:");
        for(int i=0; i<n; i++){
            System.out.printf("%d ", numbers[i]);
        }
    }
}
