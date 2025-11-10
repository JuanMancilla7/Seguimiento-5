package model;

public class ExecutiveTransport extends ServiceDelivery implements Discount {

    private VehicleType vehicleType;
    private int numberOfPassengers;
    private boolean vipService;

    public ExecutiveTransport(VehicleType vehicleType, int numberOfPassengers, String codeService,
            String clientName, double distance, boolean vipService) {
        super(codeService, clientName, calculateBaseCostVehicule(vehicleType), distance);
        this.vehicleType = vehicleType;
        this.numberOfPassengers = numberOfPassengers;
        this.vipService = vipService;
    }

    /**
     * pre: el tipo de vehículo debe estar definido
     * post: calcula el costo base según el tipo de vehículo    
     * @param type el tipo de vehículo
     * @return el costo base del vehículo
     */
    public static double calculateBaseCostVehicule(VehicleType type) {
        switch (type) {
            case ECONOMY:
                return 50000;
            case EXECUTIVE:
                return 80000;
            case LUXURY:
                return 120000;
            default:
                return 0;
        }
    }

    /**
     * pre: el tipo de vehículo debe estar definido
     * post: calcula el costo por kilómetro según el tipo de vehículo   
     * @return el costo por kilómetro del vehículo
     */
    public double calculateCostporKm() {
        switch (vehicleType) {
            case ECONOMY:
                return 80;
            case EXECUTIVE:
                return 100;
            case LUXURY:
                return 150;
            default:
                return 0;
        }
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    public int getNumberOfPassengers() {
        return numberOfPassengers;
    }

    public void setNumberOfPassengers(int numberOfPassengers) {
        this.numberOfPassengers = numberOfPassengers;
    }

    public boolean isVipService() {
        return vipService;
    }

    public void setVipService(boolean vipService) {
        this.vipService = vipService;
    }

   
    /**
     * pre: el servicio debe tener la distancia y el costo base definidos
     * post: calcula el costo total del servicio de transporte ejecutivo    
     * @return el costo total del servicio de transporte ejecutivo
     */
    @Override
    public double calculateTotalCost() {
        double costPorKm = calculateCostporKm();
        double totalCost = getBaseCost() + (getDistance() * costPorKm);

        if (numberOfPassengers > 3) {
            totalCost *= 1.10;
        }
        
        return totalCost;
    }

    /**
     * pre: el servicio debe estar correctamente inicializado
     * post: devuelve una descripción de los beneficios del servicio de transporte ejecutivo
     * @return una cadena con la descripción de los beneficios del servicio de transporte ejecutivo
     */
    @Override
    public String getBenefits() {
        return "Comodidades y atención personalizada";
    }

    /**
     * pre: el servicio debe estar correctamente inicializado
     * post: calcula el descuento aplicable al servicio de transporte ejecutivo 
     * @return el monto del descuento aplicado al servicio de transporte ejecutivo
     */
    @Override
    public double calculateDiscount() {
        if (vipService) {
            return calculateTotalCost() * 0.20;
        }
        return 0;
    }
    /**
     * pre: el servicio debe estar correctamente inicializado
     * post: devuelve una representación en cadena del servicio de transporte ejecutivo
     * @return una cadena con la representación del servicio de transporte ejecutivo
     */
    @Override
    public String toString() {
        return super.toString() + ", Tipo de vehículo: " + vehicleType + 
               ", Pasajeros: " + numberOfPassengers + ", VIP: " + (vipService ? "Sí" : "No");
    }
}
