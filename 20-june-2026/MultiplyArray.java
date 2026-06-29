class MultiplyArray
 {
  public static void main(String [] args)
   {
     int array[]={1,2,3,4,5};
     int Multiply=1;
     for(int i=1;i<array.length;i++)
      {
        Multiply=Multiply*array[i];
      }
         System.out.println("Multiply= "+ Multiply);
  
   }

 }