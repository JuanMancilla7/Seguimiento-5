package model;

import java.util.ArrayList;

public class Controller {

    private ArrayList<ServiceDelivery> services;

    public Controller() {
        services = new ArrayList<ServiceDelivery>();
        this.addParcelShipping("Santiago", 500, 1000, 1, 5);
        this.addExecutiveTransport("Ronaldo", 300, 2, 3, true);
    }

    public ShippingPriority calculateShippingPriority(int input) {
        return ShippingPriority.values()[input - 1];
    }

    public VehicleType calculateVehiculeType(int input) {
        return VehicleType.values()[input - 1];
    }

    public String getCodeSeries() {
        int code = 0;
        if (!services.isEmpty()) {
            code = services.size();
        }
        return "S-" + (code + 1);
    }

    /**
     * pre: los parámetros deben estar correctamente inicializados
     * post: agrega un servicio de paquetería a la lista de servicios    
     * @param clientName el nombre del cliente
     * @param baseCost el costo base del servicio
     * @param distance la distancia del servicio
     * @param shippingPriority la prioridad de envío
     * @param weight el peso del paquete
     * @return true si el servicio se agregó correctamente, false en caso contrario
     */
    public boolean addParcelShipping(String clientName, double baseCost, double distance,
            int shippingPriority, double weight) {

        ShippingPriority priority = calculateShippingPriority(shippingPriority);
        String code = getCodeSeries();

        ServiceDelivery service = new ParcelShipping(priority, weight, baseCost, code, clientName, distance);
        services.add(service);

        return true;
    }

    /**
     * pre: los parámetros deben estar correctamente inicializados
     * post: agrega un servicio de transporte ejecutivo a la lista de servicios 
     * @param clientName    el nombre del cliente
     * @param distance     la distancia del servicio
     * @param vehicleType el tipo de vehículo
     * @param numberOfPassengers el número de pasajeros
     * @param vipService indica si el servicio es VIP
     * @return true si el servicio se agregó correctamente, false en caso contrario
     */
    public boolean addExecutiveTransport(String clientName, double distance, int vehicleType,
            int numberOfPassengers, boolean vipService) {

        VehicleType type = calculateVehiculeType(vehicleType);
        String code = getCodeSeries();

        ServiceDelivery service = new ExecutiveTransport(type, numberOfPassengers, code, clientName, distance, vipService);
        services.add(service);

        return true;
    }

    /**
     * pre: la lista de servicios debe estar inicializada
     * post: devuelve la información de los servicios de paquetería registrados 
     * @return una cadena con la información de los servicios de paquetería registrados
     */
    public String getInfoServicesShipping() {
        String info = "";
        int count = 0;

        for (ServiceDelivery service : services) {
            if (service instanceof ParcelShipping) {
                count++;
                info += count + ". " + service.toString() + "\n";
            }
        }

        if (count == 0) {
            info = "No hay servicios de paquetería registrados.\n";
        }

        return info;
    }

    /**
     * pre: la lista de servicios debe estar inicializada
     * post: devuelve la información de los servicios de transporte ejecutivo registrados   
     * @return una cadena con la información de los servicios de transporte ejecutivo registrados
     */
    public String getInfoServicesExecutive() {
        String info = "";
        int count = 0;

        for (ServiceDelivery service : services) {
            if (service instanceof ExecutiveTransport) {
                count++;
                info += count + ". " + service.toString() + "\n";
            }
        }

        if (count == 0) {
            info = "No hay servicios de transporte ejecutivo registrados.\n";
        }

        return info;
    }
    /**
     * pre: la lista de servicios debe estar inicializada
     * post: devuelve la información de los costos y otros detalles de todos los servicios registrados
     * @return una cadena con la información de los costos y otros detalles de todos los servicios registrados
     */
    public String getInfoCostsGeneralServices() {
        String info = "";
        int count = 0;

        for (ServiceDelivery service : services) {
            count++;
            info += count + ". Servicio: " + service.getCodeService() + 
                    " - Cliente: " + service.getClientName() + "\n";
            info += "   Costo Total: $" + String.format("%.2f", service.calculateTotalCost()) + "\n";

            // Downcasting para ParcelShipping
            if (service instanceof ParcelShipping) {
                ParcelShipping parcel = (ParcelShipping) service;
                double tax = parcel.caculateTax();
                info += "   Impuesto (12%): $" + String.format("%.2f", tax) + "\n";
            }

            // Downcasting para ExecutiveTransport
            if (service instanceof ExecutiveTransport) {
                ExecutiveTransport transport = (ExecutiveTransport) service;
                double discount = transport.calculateDiscount();
                if (discount > 0) {
                    info += "   Descuento VIP (20%): $" + String.format("%.2f", discount) + "\n";
                } else {
                    info += "   Descuento: No aplica (no es servicio VIP)\n";
                }
            }

            info += "\n";
        }

        if (count == 0) {
            info = "No hay servicios registrados.\n";
        }

        return info;
    }
    /**
     * pre: la lista de servicios debe estar inicializada
     * post: devuelve la información de los beneficios de todos los servicios registrados
     * @return una cadena con la información de los beneficios de todos los servicios registrados
     */
    public String getBenefitsAllServices() {
        String info = "";
        int count = 0;

        for (ServiceDelivery service : services) {
            count++;
            info += count + ". Servicio: " + service.getCodeService() + 
                    " - Cliente: " + service.getClientName() + "\n";
            info += "   Beneficios: " + service.getBenefits() + "\n\n";
        }

        if (count == 0) {
            info = "No hay servicios registrados.\n";
        }

        return info;
    }
}

