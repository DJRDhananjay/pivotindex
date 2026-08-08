public class Main
{
	public static void main(String[] args) {
		int arr[]={1,7,3,6,5,6};
		for(int i=0;i<arr.length;i++){
		    int leftsum=0;
		    int rightsum=0;
		   for(int j=i+1;j<arr.length;j++){
		       rightsum+=arr[j];
		   }
		   for(int j=i-1;j>=0;j--){
		       leftsum=leftsum+=arr[j];
		   }
		   if(leftsum==rightsum){
		       int pivot=i;
		       System.out.print("pivot index "+pivot);
		       break;
		   }
		}
		}
}
