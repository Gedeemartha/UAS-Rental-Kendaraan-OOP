package model;

public abstract class Person {
    protected String idCard;
    protected String name;
    protected String phone;

    public Person(String idCard, String name, String phone) {
        this.idCard = idCard;
        this.name = name;
        this.phone = phone;
    }

    public String getIdCard() { return idCard; }
    public String getName() { return name; }
    public String getPhone() { return phone; }

    public abstract String getInfo();
}