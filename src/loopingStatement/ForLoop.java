package loopingStatement;

public class ForLoop {

	public static void main(String[] args) {
		//Star Pattern
/*		* 
 * 		* *
 * 		* * *
 * 		* * * *
 * 		* * * * *
 * 
 * 		
 
	int row = 5;
	
	// outer for loop
	for (int i=1;i<=row;i++)
	{
		
		// inner loop
		for (int j=1;j<=i;j++)
		{
			System.out.print("*");
		}
		System.out.println();
	}
*/	
/* I 
 * int i = 1  i<=5 = T i ++ i =2
 * 
 * int j=1 j<=i -- 1<=1 = T  j = 2
 * j=2 2<=1 = F
 * i =2 2<=5 =T
 * j=1 1<=2 =T = j++ j= 2
 * j=2 2<=2 =T  j++ = 3
 * j=3 3<=2 =F 
 * 
 *  2)
  		* * * * *
  		* * * *
  		* * *	
  		* *
  		*
  
 * 
 * 3)
 * 
 * 		* 
 * 		* *
 * 		* * *
 * 		* * * *
 		* * * * *
  		* * * *
  		* * *	
  		* *
  		*
 
 	4)	
 				*
 			  * *
 			* * *
 		  * * * * 	
 		* * * * *
 
 	5)
 		*****
 		 ****
          ***
           ** 
            *
            
6 ) 


		    *
           ** 
          ***  
         ****   
        *****   
         ****
          *** 
           **
            *
        
   7)     
        
        *
       ***        
      ***** 
     *******   
        
 */ 
		
		int row = 5;
		
		// outer loop for row
		for (int i=1;i<=row;i++)
		{
			// inner loop for spaces
			for(int j=1;j<=row-i; j++)
			{
				System.out.print(" ");
			}
			//inner loop for star
			for (int j=1;j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
			
		}
/*
 * 
 * 
 * 
 * 
 * 
 * 
 * 		
 */
		
		
		
		
		
		
		
		
		
	}

}
