abstract class vehicle {
    abstract void speed();

    abstract void mileage();

    abstract void brand();

    void wheel() {
        System.out.println("The vehicle has 4 wheels");
    }

}

class wheel extends vehicle {

    void speed() {
        System.out.println("Speed of the vehicle is 100 kmhr");
    }

    void mileage() {
        System.out.println("Mileage of the vehicle is 20 kmpl");
    }

    void brand() {
        System.out.println("Brand of the vehicle is Maruti");
    }

}

public class Abhinav {

    void main(String[] args) {
        wheel c1 = new wheel();
        c1.speed();
        c1.mileage();
        c1.wheel();

    }
}