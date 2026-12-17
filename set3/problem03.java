
class Vehicle {
    int calculateRent(int days){
        return days*500;
    }
}

class Car extends Vehicle {
    @Override
    int calculateRent(int days){
        return days*1000;
    }
}

class LuxuryCar extends Car {
    @Override
    int calculateRent(int days){
        return super.calculateRent(days) + (days*1000);
    }
}

class problem03 {
     void main() {
        Vehicle vehicles[] = { new Vehicle(), new Car(), new LuxuryCar()};
        int days = 5;
        for(Vehicle v: vehicles){
            System.out.println(v.calculateRent(days));
        }
    }
}