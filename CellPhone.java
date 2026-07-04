package Inheritance.java;

class CellPhone {
                                                        //decleration of the variables
    private String brand;
    private String cmp_name;
                                                        //creation of constructor
    public CellPhone(String brand, String cmp_name){
        this.brand = brand;
        this.cmp_name = cmp_name;
    }
                                                        //Setter Method
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setCmp_name(String cmp_name) {
        this.cmp_name = cmp_name;
    }
                                                    // Getter Method
    public String getBrand() {
        return brand;
    }
    public String getCmp_name(){
        return cmp_name;
    }
                                            //common function of the CellPhone Class
    public void Call(){
        System.out.println("calling");
    }
    public void Message(){
        System.out.println("Message sending");
    }
    public void SwitchOff(){
        System.out.println("switching off");
    }
    public void SwitchOn(){
        System.out.println("switching on");
    }

}
                                                        //new class SmartPhone extends to CellPhone class
class SmartPhone extends CellPhone{
    public SmartPhone(String brand, String cmp_name) {

        super(brand,cmp_name);
    }
    public void Game(){
        System.out.println("playing game");
    }
    public void VedioCall(){
        System.out.println("calling");
    }
    public void MultipleApp(){
        System.out.println("multiple apps are running");
    }
}
                                                    //main class of this code
class Pnc{
    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone("A15 5G", "Samsung");
        System.out.println(sp.getBrand());
        System.out.println(sp.getCmp_name());
        sp.Game();
        sp.VedioCall();
        sp.MultipleApp();
        sp.SwitchOff();
        sp.SwitchOn();
        sp.Call();
        sp.Message();

    }
}
