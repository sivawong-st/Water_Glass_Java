package glass;
 
public class WaterGlass {
    int g,w,n ;
    
    public WaterGlass(int g,int w,int n){
    this.g = g ; //ความจุของแก้ว
    this.w = w ; //น้ำในแก้วที่มี
    this.n = n ; //แก้วใบไหน
    }
    //เติมเต้มแก้ว
    public void addWater(){
      w = g ;
      System.out.println("น้ำได้ถูกเติมให้เต็มแก้วเเล้วครับ "+w+" ml. --> แก้วใบที่ "+n);
      s();
    }
    //เติมที่ต้องการ
    public void addWater(int x){
      w = w+x ;
      if(w <= g) System.out.println("น้ำได้ถูกเติมจำนวน "+x+" ml. ทำให้น้ำในแก้วมี "+w+" ml. --> แก้วใบที่ "+n); else addWater();
      s();
    }
    //เทหมดแก้ว
    public void pour(){
      if ( w != 0 ){
      w = 0 ;
      System.out.println("น้ำได้ถูกเทจนหมดแก้วเเล้วครับ "+w+" ml. --> แก้วใบที่ "+n);
      }else System.out.println("ไม่สามารถเทน้ำได้!!! เนื่องจากน้ำในเเก้วมีปริมาณไม่เพียงพอต่อการเท  : น้ำในแก้วมีเพียง"+w+" ml. --> แก้วใบที่ "+n);
      s();
    }
    //เทที่ต้องการ
    public void pour(int x){
        if( x <= w ) {
            w = w-x ;
            System.out.println("น้ำได้ถูกเทจำนวน "+x+" ml. ทำให้น้ำในแก้วมีเหลือ "+w+" ml. --> แก้วใบที่ "+n);
        }else System.out.println("ไม่สามารถเทน้ำได้!!! เนื่องจากน้ำในเเก้วมีปริมาณไม่เพียงพอต่อการเท  : น้ำในแก้วมีเพียง"+w+" ml. --> แก้วใบที่ "+n);
        s();
    }
    //เทน้ำไปอีกแก้ว
    public void Po(int x ,WaterGlass a){
         if( x <= w ) {
            w = w-x ;
            System.out.println("น้ำได้ถูกเทจำนวน "+x+" ml. ทำให้น้ำในแก้วมีเหลือ "+w+" ml. --> แก้วใบที่ "+n);
            a.addWater(x);
        }else {System.out.println("ไม่สามารถเทน้ำได้!!! เนื่องจากน้ำในเเก้วต้นทางมีปริมาณไม่เพียงพอต่อการเท  : น้ำในแก้วมีเพียง "+w+" ml. --> แก้วใบที่ "+n); s();}
    }
    //
    private void s(){
    System.out.println("---------------------------------------------------------------------------------");
    }
    
} 