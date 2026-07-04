class Rectangle {
     public int length;
     public int width;
     public int area(){
         return (length * width);
     }
     public int perimeter(){
         return (2 * (length + width));
     }
     public boolean isSquare(){
         if(length == width){
             return true;
         }
         else  {
             return false;
         }
     }
}
public class Rectangle1{
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.length = 10;
        rect.width = 10;
        System.out.println("area "+rect.area());
        System.out.println("perimeter "+rect.perimeter());
        System.out.println("square "+rect.isSquare());
    }
}
