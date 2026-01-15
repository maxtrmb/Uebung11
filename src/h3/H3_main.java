package h3;

public class H3_main {

    public static int[] mergeSort(int[] arr) {
    	
        if (arr.length <= 1) {
        	
            return arr;
            
        }

        int mid = arr.length / 2;

        int[] left = new int[mid];
        int[] right = new int[arr.length - mid];

        for (int i = 0; i < mid; i++) {
        	
            left[i] = arr[i];
            
        }

        for (int i = mid; i < arr.length; i++) {
        	
            right[i - mid] = arr[i];
            
        }

        left = mergeSort(left);
        right = mergeSort(right);

        return merge(left, right);
        
    }

    private static int[] merge(int[] a, int[] b) {
    	
        int[] result = new int[a.length + b.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {
        	
            if (a[i] <= b[j]) {
            	
                result[k++] = a[i++];
            } 
            
            else {
            	
                result[k++] = b[j++];
                
            }
            
        }

        while (i < a.length) {
        	
            result[k++] = a[i++];
            
        }

        while (j < b.length) {
        	
            result[k++] = b[j++];
            
        }

        return result;
        
    }

    public static void main(String[] args) {
    	
        int[] arr = {4,6,29,5,10,32};

        int[] sorted = mergeSort(arr);

        for (int i = 0; i < sorted.length; i++) {
        	
            System.out.print(sorted[i] + " ");
            
        }
 
		// TODO Auto-generated method stub

	}

}
