package arrays;

public class arraybasics {
    public static void main(String[] args) {
        // Declaration of arrays
        int arr[];
        int[] abb;

        // allocation

        arr = new int[10];

        // initialisation

        int marks[] = {10, 20, 30, 40, 50, 60};
        int n = marks.length;

        // Loop through an array
        for(int i=0; i<=n-1; i++){
            System.out.println(marks[i]);
        }
        // loop through for each loop
        System.out.println("Using For Each LOOP");
        for(int numbers: marks){
            System.out.println(numbers);
        }
    }
}
