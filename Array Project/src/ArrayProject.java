import java.util.Scanner;
public class ArrayProject
    { 

		public static void main(String[] args)
		{
		int counter = 0;
		int []numbers = new int [100];
		for(int i = 0; i < numbers.length; i++)
			
			{
				numbers [i]= (int) (Math.random()*90)+10;
				System.out.println(numbers [i]);
	
			
				 if (numbers[i] % 2 == 1 )
					 {
						 counter = counter + 1;

					
							  
					 }
			}
			System.out.println(" You have " + counter +  " odd numbers");
		
		}
		


			}

    
