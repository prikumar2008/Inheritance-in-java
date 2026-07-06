package Interface.java;

//multiple inheritance achieved using the interfaces ok
class Phone{
    public void call(){
        System.out.println("Calling phone...");
    }
    public void sms(){
        System.out.println("SMSing phone...");
    }
}
interface ICamera{
    void click();
    void record();
}
interface IMusicPlayer{
    void play();
    void stop();
}
class SmartPhone extends Phone implements ICamera, IMusicPlayer{
    public void call(){
        System.out.println("Prince...");
    }
    public void sms(){
        System.out.println("Nisha");
    }
    @Override
    public void click() {
        System.out.println("Click on smart phone camera");
    }
    @Override
    public void record() {
        System.out.println("Recording smart phone camera");
    }
    @Override
    public void play() {
        System.out.println("Playing smart phone camera");
    }
    @Override
    public void stop() {
        System.out.println("Stopping smart phone camera");
    }
}
public class InterfaceExample {
    public static void main(String[] args){

        SmartPhone sm = new SmartPhone();
        sm.click();
        sm.record();
        sm.play();
        sm.stop();
        sm.call();
        sm.sms();

        Phone p = new SmartPhone();
        p.call();
        p.sms();

        IMusicPlayer i = new SmartPhone();
        i.play();
        i.stop();

        ICamera ic = new SmartPhone();
        ic.record();
        ic.click();
    }
}
