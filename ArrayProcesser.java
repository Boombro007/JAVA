public class ArrayProcesser {
    public static int getElement(int arr[],int index){
        try{
            int n = arr[index];
            return n;
        }
        catch(ArrayIndexOutOfBoundsException e){
            return -1;
        }
        catch(NullPointerException e){
            return -2;
        }
    }
    public static void main(String[] args) {
        int arr[] = {10,15,20,25,30};
        int i = 3;
        System.out.println("Number at index : " + i + " is : " + ArrayProcesser.getElement(arr, i));
        System.out.println("Number at index : " + 7 + " is : " + ArrayProcesser.getElement(arr, 7));
        System.out.println("Number at index : " + i + " is : " + ArrayProcesser.getElement(null, i));
    }
}