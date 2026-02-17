import java.util.Scanner;
class Practice4
{
	public static void main(String[]args)
	{
	    Scanner sc=new Scanner(System.in);
		System.out.print("enter the Array length :");
		int len =sc.nextInt();
		int arr[]=new int[len];
		for(int i=0;i<arr.length;i++)
		{
			System.out.print("arr["+i+"]");
			 arr[i]=sc.nextInt();
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+ " ");
		}
		System.out.println();
			
		for(int i=1;i<7;i++)
		{
			
			System.out.println("1. TO FIND THE MAXIMUM OF THE ARRAY");
			System.out.println("2. TO FIND THE MINIMUM OF THE ARRAY");
			System.out.println("3. TO FIND THE SECOND MAXIMUM OF THE ARRAY");
			System.out.println("4.TO FIND THE SECOND MINIMUMMUM OF THE ARRAY");
			System.out.println("5.TO SWAP THE ARRAY");
			System.out.println("6.TO FIND AVERAGE");
			System.out.print("Enter the choise :");
			int choise=sc.nextInt();
			switch(choise)
			{
				case 1:
				{
					int max=arr[0];
					for(  i=1;i<arr.length;i++)
					{
						if(arr[i]>max)
						{
							max=arr[i];
						}
					
						
					}
				    System.out.println("the maximum value of the array is :"+max);
					break;
					
				}
				case 2:
				{
					int min=arr[0];
					for( i=1;i<arr.length;i++)
					{
						if(arr[i]<min)
						{
							min=arr[i];
						}
						
					}
					System.out.println("the minimum value of the array is :"+min);
					break;
				}
				case 3:
				{
					 int max=arr[0];
					int secondmax=0;
					for( i=1;i<arr.length;i++)
					{
						if(arr[i]>max)
						{
							secondmax=max;
							max=arr[i];
						}
						else if(arr[i] > secondmax && arr[i] != max)
						{
						    secondmax=arr[i];
						}
					
						
						else
						{
						    System.out.println("no second maximum");
						}
						System.out.println("the second maximum value is :"+secondmax);
						
					}
					break;
					
				}
				case 4:
				{
					
                   int min = arr[0];
					for( i = 0 ; i < arr.length ; i++)
					{
						if(arr[i] < min)
						{
							min = arr[i];
						}
					}
					
					
					int secondmin = arr[0];
					
					for ( i = 0; i<arr.length;i++)
					{
						if(arr[i] < secondmin && arr[i] > min)
						{
							secondmin = arr[i];
						}
					}
					 System.out.println("the second minimum value is :"+secondmin);
					 break;
					}
					
				
				case 5:
				{
					for(  i=0;i<arr.length/2;i++)
		              {
						  
			             int temp=arr[i];
			             int back=arr.length-1-i;
			             arr[i]=arr[back];
			             arr[back]=temp;	
		              }
					  for(  i=0;i<arr.length;i++)
					  {
						  System.out.println(arr[i]+ " ");
					  }
					  break;
		

				}
				case 6:
				{
					int avg=0;
					for(  i=0;i<arr.length;i++)
					{
						avg=avg+arr[i];
					}
					
				    System.out.println("the average of the array is :"+avg);
					break;
				}
				
				default:
				{
					System.out.println("enter the coorect choise");
				}
		      }
			}
}
}
			
			
			
			
		
			



