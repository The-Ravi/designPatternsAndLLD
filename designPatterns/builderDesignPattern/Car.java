package builderDesignPattern;

public class Car {

    private int number;
    private String model;
    private String name;
    private String company;
    
    private Car(CarBuilder builder){
        this.number = builder.number; 
        this.model = builder.model;
        this.name = builder.name;
        this.company = builder.company;
    }


    public int getNumber(){
        return number;
    }

    public String getModel(){
        return model;
    }

    public String getName(){
        return name;
    }

    public String getCompany(){
        return company;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return ("number : "+ number +" name :" + name + " company :" + company +" model : " + model);
    }


    static class CarBuilder{
        
        private int number;
        private String model;
        private String name;
        private String company;

        public CarBuilder(){

        }


        public CarBuilder setNumber(int number){
            this.number = number;
            return this;
        }

        public CarBuilder setModel(String model){
            this.model = model;
            return this;
        }

        public CarBuilder setName(String name){
            this.name = name;
            return this;
        }

        public CarBuilder setCompany(String company){
            this.company = company;
            return this;
        }

        public Car build(){
            Car c = new Car(this);
            return c;
        }
    }
}
