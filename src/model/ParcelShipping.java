package model;

public class ParcelShipping extends ServiceDelivery implements Taxes {

    private ShippingPriority shippingPriority;
    private double weight;

    public ParcelShipping(ShippingPriority shippingPriority, double weight, double baseCost, String codeService,
            String clientName, double distance) {
        super(codeService, clientName, baseCost, distance);
        this.shippingPriority = shippingPriority;
        this.weight = weight;
    }

    public ShippingPriority getShippingPriority() {
        return shippingPriority;
    }

    public void setShippingPriority(ShippingPriority shippingPriority) {
        this.shippingPriority = shippingPriority;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    /**
     * pre: los atributos deben estar correctamente inicializados
     * post: calcula el costo total del servicio de paquetería
     * @return el costo total del servicio de paquetería
     */
    @Override
    public double calculateTotalCost() {
        double totalCost = getBaseCost() + (getDistance() * 80) + (getWeight() * 5);
        
        if (shippingPriority == ShippingPriority.URGENT) {
            totalCost *= 1.15;
        }
        
        return totalCost;
    }

    /**
     * pre: los atributos deben estar correctamente inicializados
     * post: devuelve los beneficios del servicio de paquetería
     * @return una cadena con la descripción de los beneficios del servicio de paquetería
     */
    @Override
    public String getBenefits() {
        return "Seguimiento y seguro de envío";
    }

    /**
     * pre: el servicio debe tener el costo total definido
     * post: calcula el impuesto del servicio de paquetería
     * @return el impuesto del servicio de paquetería
     */
    @Override
    public double caculateTax() {
        return calculateTotalCost() * 0.12;
    }


    /**
     * pre: los atributos deben estar correctamente inicializados
     * post: devuelve una representación en cadena del servicio de paquetería   
     * @return una cadena con la representación del servicio de paquetería
     */
    @Override
    public String toString() {
        return super.toString() + ", Peso: " + weight + " kg, Prioridad: " + shippingPriority;
    }
}