public final class Singleton{
    private static Singleton instance = null;
    private String attribut1;
     private int attribut2;
     private Singleton(){
        super();
     }
     public static Singleton getInstance(){
        if (instance == null ) {
            instance = new Singleton();
        }
        return instance;
     }
     public void op1(int x,int y,int z){
        this.attribut1 = "Bonjour";
     }
     
     public void op2(int x,int y,int z){
     }

     public static void main(String[] args){
        Singleton.getInstance().op1(1,2 , 3);
        
        Singleton.getInstance().op2(3,4 , 5);
        
     }
}