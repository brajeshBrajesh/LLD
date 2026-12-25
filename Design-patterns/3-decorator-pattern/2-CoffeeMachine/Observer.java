interface Coffee{
    int getCost();
}

class Espresso implements Coffee{
    public Espresso(){
        System.out.print("Espresso ");
    }
    public int getCost(){
        return 100;
    }
}

class Cappuccino implements Coffee{
    public Cappuccino(){
        System.out.print("Cappuccino ");
    }
    public int getCost(){
        return 200;
    }
}

class CoffeeDecorator implements Coffee{
    Coffee coffee;
    public CoffeeDecorator( Coffee coffee){
        this.coffee = coffee;
    }
    public int getCost(){
        return coffee.getCost();
    }
}

class Milk extends CoffeeDecorator{
    Coffee coffee;
    public Milk(Coffee coffee){
        super(coffee);
        System.out.print("Milk ");
        this.coffee = coffee;
    }

    public int getCost(){
        return coffee.getCost() +10;
    }

    
}

class Cream extends CoffeeDecorator{
    Coffee coffee;
    public Cream(Coffee coffee){
        super(coffee);
        System.out.print("Cream ");
        this.coffee = coffee;
    }

    public int getCost(){
        return coffee.getCost() +20;
    }
    
    
}

class Sugar extends CoffeeDecorator{
    Coffee coffee;
    public Sugar(Coffee coffee){
        super(coffee);
        System.out.print("Sugar ");
        this.coffee = coffee;
    }
    
    public int getCost(){
        return coffee.getCost() +30;
    }
    
}

public class Observer {
    public static void main(String [] args){
        Coffee coffee= new Sugar(
            new Cream(
                new Sugar(
                    new Espresso()
                )
                
            )
        );
        System.out.println(coffee.getCost());

    }
}