public class Pizza{
    private int price;
    private int extraCheesePrice = 100;
    private int extraToppingsPrice = 150;
    private int parcel = 20;
    private boolean veg;
    public Pizza(boolean veg){
        this.veg = veg;
        if(this.veg){
            this.price = 300;
        }
        else{
            this.price = 400;
        }
    }
    public void addExtraCheese(){
        this.price += extraCheesePrice; 
    }
    public void addExtraToppings(){
        this.price += extraToppingsPrice;
    }
    public void takeAway(){
        this.price += parcel; 
    }
    public void getBill(){
        System.out.println(this.price);
    }
}