import java.util.Scanner;

class WorkShop {

    static int choice;
    static Car[] listCar = new Car[5];

    public static void main(String[] args) {
        Scanner AddCars = new Scanner(System.in);
        do {

            System.out.println("Enter your choice: ");
            System.out.println("1-Add Car: ");
            System.out.println("2-Remove Car: ");
            System.out.println("3-Display Cars: ");
            System.out.println("4-Search Car: ");
            System.out.println("5-Update Car Issue: ");
            System.out.println("6-Exit");
            
            try{
                choice = AddCars.nextInt();
                AddCars.nextLine();
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number between 1 and 6.");
                AddCars.nextLine();
                continue;
            }
            

            switch (choice) {
                case 1:
                    if (isFull()) {
                        System.out.println("Car park is full");
                        break;
                    }
                    System.out.println("Enter car Model: ");
                    System.out.println("Available cars are: Hyundai, Kia");
                    String car = AddCars.nextLine();

                    if (car.equalsIgnoreCase("Hyundai") || car.equalsIgnoreCase("Kia")) {
                        System.out.println("Enter name of cars: ");
                        String name = AddCars.nextLine();

                        System.out.println("Enter car plate number: ");
                        String plateNumber = AddCars.nextLine();
                        if (isDuplicate(plateNumber)) {
                            System.out.println("Car with this plate number already exists.");
                            break;
                        }

                        System.out.println("Enter issue: ");
                        String issue = AddCars.nextLine();
                        Car newCar = new Car(name, car, plateNumber, issue);

                        push(newCar);

                    } else {
                        System.out.println("Car not available");
                    }

                    break;

                case 2:
                    System.out.println("Enter car plate number to remove: ");
                    String plateNumber = AddCars.nextLine();
                    pop(plateNumber);
                    break;
                    

                case 3:
                    display();
                    break;
                case 4:
                    System.out.println("Enter car plate number to search: ");
                    String carToSearch = AddCars.nextLine();
                    searchCar(carToSearch);
                    break;
                case 5:
                    System.out.println("Enter car plate number to update issue: ");
                    String carToUpdate = AddCars.nextLine();

                    if (!isDuplicate(carToUpdate)) {
                        System.out.println("Car with this plate number does not exist.");
                        break;
                    }

                    System.out.println("Enter new issue for the car: ");
                    String newIssue = AddCars.nextLine();
                    updateCarIssue(carToUpdate, newIssue);
                    break;
                case 6:
                    System.out.println("Thank you for using the car park system ");
                    break;
                    

                default:
                    System.out.println("sorry try again (1-6)");
                    break;
            }

        } while (choice != 6);
        AddCars.close();
    }

    public static void push(Car car) {
        for(int i = 0; i < listCar.length; i++) {
            if (listCar[i] == null) {
                listCar[i] = car;
                System.out.println("Car added to park: " + car);
                return;
            }
        }
        System.out.println("Car park is full");
    }

    public static void pop(String plateNumber) {
        for (int i = 0; i < listCar.length; i++) {
            if (listCar[i] != null && listCar[i].getPlateNumber().equalsIgnoreCase(plateNumber)) {
                System.out.println("Car removed from park: " + listCar[i]);
                listCar[i] = null;
                return;
            }
        }
        System.out.println("No car found with plate number: " + plateNumber);
    }
    
    

    public static void display() {
        boolean isEmpty = true;
        for(int i = 0; i < listCar.length; i++) {
                if (listCar[i] != null) {
                    System.out.println("Car at park: " + "A " + i + " " + listCar[i]);
                    isEmpty = false;
                }
            }
        if (isEmpty) {
            System.out.println("No cars in the park.");
        }
            }


    public static void searchCar(String plateNumber) {
        for (int i = 0; i < listCar.length; i++) {
            if (listCar[i] != null && listCar[i].getPlateNumber().equalsIgnoreCase(plateNumber)) {
                System.out.println("Car found at park: " + "A " + i+ " " + listCar[i]);
                return;
            }
        }
        System.out.println("Car not found");
    }
    public static boolean isFull() {
        for(int i = 0; i < listCar.length; i++) {
            if (listCar[i] == null) {
                return false;
            }
        }
        return true;
    }
    public static boolean isDuplicate(String plateNumber) {
        for(int i = 0; i < listCar.length; i++) {
            if (listCar[i] != null && listCar[i].getPlateNumber().equalsIgnoreCase(plateNumber)) {
                return true;
            }
        }
        return false;
    }
    public static void updateCarIssue(String plateNumber, String newIssue) {
        for (int i = 0; i < listCar.length; i++) {
            if (listCar[i] != null && listCar[i].getPlateNumber().equalsIgnoreCase(plateNumber)) {
                listCar[i].setIssueCar(newIssue);
                System.out.println("issue updated successfully: " + listCar[i]);
                return;
            }
        }
        System.out.println("Car not found");
    }
}


class Car {
        private String nameCar;
        public String getNameCar() {
            return nameCar;
        }
        public void setNameCar(String nameCar) {
            this.nameCar = nameCar;
        }
        public String getModelCar() {
            return modelCar;
        }
        public void setModelCar(String modelCar) {
            this.modelCar = modelCar;
        }
        public String getPlateNumber() {
            return plateNumber;
        }
        public void setPlateNumber(String plateNumber) {
            this.plateNumber = plateNumber;
        }
        public String getIssueCar() {
            return issueCar;
        }
        public void setIssueCar(String issueCar) {
            this.issueCar = issueCar;
        }
        private String modelCar;
        private String plateNumber;
        private String issueCar;

        public Car(String name, String model, String plateNumber, String issue) {
            this.nameCar = name;
            this.modelCar = model;
            this.plateNumber = plateNumber;
            this.issueCar = issue;
        }
        @Override
        public String toString() {
            return "Car{" +
                    "nameCar='" + nameCar + '\'' +
                    ", modelCar='" + modelCar + '\'' +
                    ", plateNumber='" + plateNumber + '\'' +
                    ", issueCar='" + issueCar + '\'' +
                    '}';
        }

    }
