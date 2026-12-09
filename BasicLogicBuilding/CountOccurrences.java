package BasicLogicBuilding;


public class CountOccurrences {
    public static void main(String[] args) {
        int[] arr={12,13,14,12,15,12,12};

        int target=12;
        int count=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                count++;
            }
        }
        System.out.println("The number repeated "+count+ " times");
    }
    
}
