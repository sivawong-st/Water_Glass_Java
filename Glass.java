package glass;
 
public class Glass {
    public static void main(String[] args) {
        WaterGlass mg1 = new WaterGlass(300,150,1); //ความจุของแก้ว น้ำในแก้วที่มี แก้วใบไหน
        WaterGlass mg2 = new WaterGlass(600,100,2); //ความจุของแก้ว น้ำในแก้วที่มี แก้วใบไหน
        
        mg1.addWater(20);
        mg1.pour(1000);
        mg2.addWater();
        
        mg1.pour(70);
        mg2.pour(110);
        
        mg1.Po(10,mg2);
        mg2.Po(100,mg1);
        
        mg1.pour(0);
        mg2.pour();
        mg2.addWater();
        mg2.Po(100,mg1);
        mg1.Po(300,mg2);
    }   
}