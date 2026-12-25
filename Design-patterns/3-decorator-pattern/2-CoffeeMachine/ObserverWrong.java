
interface Coffee {
    double getCost();
}

class Espresso implements Coffee {
    public double getCost() {
        return 100;
    }
}

class Cappuccino implements Coffee {
    public double getCost() {
        return 120;
    }
}

// Coffee with milk
class EspressoWithMilk implements Coffee {
    public double getCost() {
        return 110;
    }
}

// Coffee with milk and sugar
class EspressoWithMilkAndSugar implements Coffee {
    public double getCost() {
        return 115;
    }
}

// Coffee with milk, sugar and whipped cream
class EspressoWithMilkSugarAndCream implements Coffee {
    public double getCost() {
        return 130;
    }
}
