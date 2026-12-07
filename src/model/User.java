package model;

public abstract class User{

    protected String name;
    private static int nextID = 100;
    protected int ID;
    protected String password;

    public User(String name, String password){
        this.name = name;
        this.ID = nextID++;
        this.password = password;
    }

    public void userInfo(){
        System.out.println("Name: " + this.name + "\nID: " + this.ID);
    }

    public boolean checkPassword(String password){
        if(this.password.equals(password)){
            return true;
        }
        else 
            return false;
    }

    public void setPassword(String password){
        this.password = password;
    }

    public String getName(){
        return this.name;
    }

    public int getID(){
        return this.ID;
    }

    public abstract void displayMenu();
}