package FinalProject;

public class Customer extends Person {
    private int phoneNumber;
    private String address;
    private int soLanMua;
    protected static int countCustomer;
    public Customer(String id, String name, int age, int phoneNumber, String address){
        super(id, name, age);
        this.phoneNumber = phoneNumber;
        this.address = address;
        countCustomer++;
    }
    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public int getPhoneNumber() {
        return this.phoneNumber;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getAddress() {
        return this.address;
    }
    public void tangSoLanMua(){
        soLanMua++;
    }
    public int getSoLanMua() {
        return this.soLanMua;
    }
    @Override
    public String displayInfo() {
        return "\n- Khach hang: " + getName() + 
                "\n- SDT: " + phoneNumber + 
                "\n- Dia chi: " + address;
    }
}