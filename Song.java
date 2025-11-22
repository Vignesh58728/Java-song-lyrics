public class Song
{
   public static void main(String[] args) throws InterruptedException
 {
     String[] lines =
      {
         "\n Paadhi jeevan kondu dhegam vaazhndhu vandhadho..haan.\r\n" +
         "Meedhi jeevan unnai partha podhu vandhadhoo..ooo\r\n" +
         "Edho sugam ulloorudhae\r\n" +
         "Enoo manam thallaadudhae\r\n" +
         "Virundhai peravaa\r\n" +
         "Maarboodu kangal moodavaa..\r\n" +
         "Malarae…. mounamaa ..aaa\r\n" +
         "NEXT C LANGUAGE "
     };
     double[] lineTimes={0.0,5.0,8.0,10.0,13.0,16.0,18.0};
     double wordDelay=0.090;
     long startTime=System.currentTimeMillis();
     for(int i=0;i<lines.length;i++)
      {
         String[] words=lines[i].split("");
         while ((System.currentTimeMillis()-startTime)<lineTimes[i]*1000) 
         {
            Thread.sleep(7);
         }
         for(String word:words)
         {
            System.out.print(word+"");
            System.out.flush();
            Thread.sleep((long)(wordDelay*1000));
         }
         System.err.println();

      }
   }
}