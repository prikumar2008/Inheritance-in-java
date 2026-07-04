package Inheritance.java;

class Customer {
    private String name;
    private String phno;

    public Customer(String name, String phno) {
        this.name = name;
        this.phno = phno;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getPhno() {
        return phno;
    }
    public void setPhno(String phno) {
        this.phno = phno;
    }
    public void Paybill(){
        System.out.println("bill payed");
    }
}

class Member extends Customer{
    private String email;
    private String coustId;

    public Member(String name, String phno, String email, String coustId) {
        super(name, phno);
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getCoustId() {
        return coustId;
    }
    public void setCoustId(String coustId) {
        this.coustId = coustId;
    }
    public void Callback(){
        System.out.println("Member callback");
    }
}
class Reply{
    public static void main(String[] args) {
        Member mc = new Member("Prince","7073220268","pncchoudhary@gmail.com","24bcon0694");
        System.out.println(mc.getName());
        System.out.println(mc.getPhno());
        System.out.println(mc.getEmail());
        System.out.println(mc.getCoustId());
        mc.Paybill();
        mc.Callback();
    }
}