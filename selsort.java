import java.util.Scanner;
class selsort{
    void sort(int[] arr){
        int n=arr.length;
        for(int i=0; i<n; i++){
            int min_idx=i;
            for(int j=i+1; j<n; j++){
                if(arr[j]>arr[min_idx]){
                    min_idx=j;
                }
                int temp=arr[j];
                arr[j]=arr[min_idx];
                arr[min_idx]=temp;
            }
        }
    }
    void printarr(int[] arr){
        int n=arr.length;
        for(int i=0; i<n; i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of elments:");
        int amount=sc.nextInt();
        int[] arr=new int[amount];
        System.out.println("enter the elements: ");
        for(int i=0; i<amount; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("sorted array:");
        selsort ob=new selsort();
        ob.sort(arr);
        ob.printarr(arr);
        System.out.println(arr);
    }
}