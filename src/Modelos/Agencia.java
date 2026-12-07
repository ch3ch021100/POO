package Modelos;

import java.io.Serializable;
import java.util.LinkedList;

public class Agencia implements Serializable {
    private int id;
    private String nombre;
    private LinkedList<Usuario> misUsuarios;
    private LinkedList<Viaje> misViajes;
    private LinkedList<Municipio> misMunicipios;
    private LinkedList<Aerolinea> misAerolineas;
    private LinkedList<Hotel> misHoteles;
    private LinkedList<Plan> misPlanes;
    private LinkedList<ActividadTuristica> misActividadesTuristicas;
    private LinkedList<Trayecto> misTrayectos;
    private LinkedList<Aeronave> misAeronaves;

    public Agencia(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.misUsuarios = new LinkedList<>();
        this.misViajes = new LinkedList<>();
        this.misMunicipios = new LinkedList<>();
        this.misAerolineas = new LinkedList<>();
        this.misHoteles = new LinkedList<>();
        this.misPlanes = new LinkedList<>();
        this.misActividadesTuristicas = new LinkedList<>();
        this.misTrayectos = new LinkedList<>();
        this.misAeronaves = new LinkedList<>();
    }
    // 1. Promedio de actividades por plan (en viajes que tienen trayectos aéreos y terrestres)
    public double reporte1PromedioActividadesPorPlan() {
        int totalActividades = 0;
        int totalPlanes = 0;

        for (Viaje actual : this.misViajes) {
            boolean tieneAereo = false;
            boolean tieneTerrestre = false;

            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() != null) {
                    if (actual2.getVuelo().getVehiculo() instanceof Aeronave) {
                        tieneAereo = true;
                    } else if (actual2.getVuelo().getVehiculo() instanceof Carro) {
                        tieneTerrestre = true;
                    }
                }
            }

            if (tieneAereo && tieneTerrestre) {
                for (PlanViaje actual2 : actual.getMisPlanViaje()) {
                    if (actual2.getPlan() != null) {
                        totalActividades += actual2.getPlan().getMisActividadPlan().size();
                        totalPlanes++;
                    }
                }
            }
        }

        if (totalPlanes > 0) {
            return (double) totalActividades / totalPlanes;
        } else {
            return 0;
        }
    }

    // 2. Mínimo costo de trayecto aéreo por aerolínea
    public double reporte2MinimoCostoAereoPorAerolinea(int idAerolinea) {
        Aerolinea aeroBuscada = null;
        for (Aerolinea actual : this.misAerolineas) {
            if (aeroBuscada == null && actual.getId() == idAerolinea) {
                aeroBuscada = actual;
            }
        }
        if (aeroBuscada == null) {
            return 0;
        }

        double minimo = Double.MAX_VALUE;
        boolean encontrado = false;

        for (Viaje actual : this.misViajes) {
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() instanceof Aeronave) {
                    Aeronave av = (Aeronave) actual2.getVuelo().getVehiculo();
                    if (aeroBuscada.getMisAeronaves().contains(av)) {
                            for (Trayecto actual3 : actual2.getMisTrayectos()) {
                                double costo = actual3.getCosto();
                                if (costo < minimo) {
                                    minimo = costo;
                                    encontrado = true;
                                }
                            }
                        }
                    }
                }
            }


        if (encontrado) {
            return minimo;
        } else {
            return 0;
        }
    }

    // 3. Cantidad de viajes con actividad específica y vehículo del hotel con menos habitaciones
    public int reporte3ViajesActividadYHotelMenosHabitaciones(int idActividad) {
        Hotel hotelMenor = null;
        int minHabitaciones = Integer.MAX_VALUE;

        for (Hotel actual : this.misHoteles) {
            if (actual.getMisHabitaciones().size() < minHabitaciones) {
                minHabitaciones = actual.getMisHabitaciones().size();
                hotelMenor = actual;
            }
        }
        if (hotelMenor == null) {
            return 0;
        }

        int contadorViajes = 0;
        for (Viaje actual : this.misViajes) {
            boolean tieneActividad = false;
            boolean tieneCarroHotel = false;

            for (PlanViaje actual2 : actual.getMisPlanViaje()) {
                for (ActividadPlan actual3 : actual2.getPlan().getMisActividadPlan()) {
                    if (actual3.getActividadTuristica().getId() == idActividad) {
                        tieneActividad = true;
                    }
                }
            }

            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() instanceof Carro) {
                    Carro c = (Carro) actual2.getVuelo().getVehiculo();
                    if (hotelMenor.getMisCarros().contains(c)) {
                        tieneCarroHotel = true;
                    }
                }
            }

            if (tieneActividad && tieneCarroHotel) {
                contadorViajes++;
            }
        }
        return contadorViajes;
    }

    // 4. Suma total de costos de vuelos para un cliente específico
    public double reporte4SumaCostosVuelosCliente(int idCliente) {
        double sumaTotal = 0;
        for (Viaje actual : this.misViajes) {
            boolean esDelCliente = false;
            for (ViajeCliente actual2 : actual.getMisViajeCliente()) {
                if (actual2.getCliente().getId() == idCliente) {
                    esDelCliente = true;
                }
            }
            if (esDelCliente) {
                for (Itinerario actual2 : actual.getMisItinerarios()) {
                    if (actual2.getVuelo() != null) {
                        sumaTotal += actual2.getVuelo().getCosto();
                    }
                }
            }
        }
        return sumaTotal;
    }

    // 5. Hoteles con habitaciones reservadas en viajes con plan de al menos 3 actividades
    public LinkedList<Hotel> reporte5HotelesEnViajesConPlan3Actividades() {
        LinkedList<Hotel> hotelesResultado = new LinkedList<>();

        for (Viaje actual : this.misViajes) {
            boolean planValido = false;
            for (PlanViaje actual2 : actual.getMisPlanViaje()) {
                if (actual2.getPlan().getMisActividadPlan().size() >= 3) {
                    planValido = true;
                }
            }

            if (planValido) {
                for (Itinerario actual2 : actual.getMisItinerarios()) {
                    for (ItinerarioHabitacion actual3 : actual2.getMisItinerarioHabitacion()) {
                        Habitacion hab = actual3.getHabitacion();
                        for (Hotel actual4 : this.misHoteles) {
                            if (actual4.getMisHabitaciones().contains(hab) && !hotelesResultado.contains(actual4)) {
                                hotelesResultado.add(actual4);
                            }
                        }
                    }
                }
            }
        }
        return hotelesResultado;
    }

    // 6. Promedio de trayectos por viaje para clientes con más de un viaje
    public double reporte6PromedioTrayectosClientesMasDeUnViaje() {
        int totalTrayectos = 0;
        int totalViajes = 0;

        for (Usuario actual : this.misUsuarios) {
            if (actual instanceof Cliente) {
                Cliente c = (Cliente) actual;
                if (c.getMisViajeCliente().size() > 1) {
                    for (ViajeCliente actual2 : c.getMisViajeCliente()) {
                        totalTrayectos += actual2.getViaje().getMisItinerarios().size();
                        totalViajes++;
                    }
                }
            }
        }

        if (totalViajes > 0) {
            return (double) totalTrayectos / totalViajes;
        } else {
            return 0;
        }
    }

    // 7. Máximo número de actividades en un plan (en viajes con trayecto terrestre)
    public int reporte7MaxActividadesPlanViajeTerrestre() {
        int maxActividades = 0;

        for (Viaje actual : this.misViajes) {
            boolean tieneTerrestre = false;
            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() instanceof Carro) {
                    tieneTerrestre = true;
                }
            }

            if (tieneTerrestre) {
                for (PlanViaje actual2 : actual.getMisPlanViaje()) {
                    int cant = actual2.getPlan().getMisActividadPlan().size();
                    if (cant > maxActividades) {
                        maxActividades = cant;
                    }
                }
            }
        }
        return maxActividades;
    }

    // 8. Conteo de clientes por aerolínea y actividad en municipio específico
    public int reporte8ConteoClientesAerolineaYActividadMunicipio(int idAerolinea, int idActividad, int idMunicipio) {
        Aerolinea aeroBuscada = null;
        for (Aerolinea actual : this.misAerolineas) {
            if (aeroBuscada == null && actual.getId() == idAerolinea) {
                aeroBuscada = actual;
            }
        }
        if (aeroBuscada == null) {
            return 0;
        }

        LinkedList<Cliente> clientesUnicos = new LinkedList<>();

        for (Viaje actual : this.misViajes) {
            boolean usaAerolinea = false;
            boolean tieneActividadEnMunicipio = false;

            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() instanceof Aeronave) {
                    Aeronave av = (Aeronave) actual2.getVuelo().getVehiculo();
                    if (aeroBuscada.getMisAeronaves().contains(av)) {
                        usaAerolinea = true;
                    }
                }
            }

            for (PlanViaje actual2 : actual.getMisPlanViaje()) {
                for (ActividadPlan actual3 : actual2.getPlan().getMisActividadPlan()) {
                    ActividadTuristica actividadTuristica = actual3.getActividadTuristica();
                    if (actividadTuristica.getId() == idActividad && actividadTuristica.getMunicipio() != null && actividadTuristica.getMunicipio().getId() == idMunicipio) {
                        tieneActividadEnMunicipio = true;
                    }
                }
            }

            if (usaAerolinea && tieneActividadEnMunicipio) {
                for (ViajeCliente actual2 : actual.getMisViajeCliente()) {
                    if (!clientesUnicos.contains(actual2.getCliente())) {
                        clientesUnicos.add(actual2.getCliente());
                    }
                }
            }
        }
        return clientesUnicos.size();
    }

    // 9. Suma total de costos de transporte para un viaje específico
    public double reporte9SumaCostosTransporteViaje(int idViaje) {
        double suma = 0;
        for (Viaje actual : this.misViajes) {
            if (actual.getId() == idViaje) {
                for (Itinerario actual2 : actual.getMisItinerarios()) {
                    if (actual2.getVuelo() != null) {
                        suma += actual2.getVuelo().getCosto();
                    }
                }
            }
        }
        return suma;
    }

    // 10. Planes con actividad específica contratados por clientes con más de un viaje
    public LinkedList<Plan> reporte10PlanesConActividadClientesFrecuentes(int idActividad) {
        LinkedList<Plan> planesResultado = new LinkedList<>();

        for (Usuario actual : this.misUsuarios) {
            if (actual instanceof Cliente) {
                Cliente cliente = (Cliente) actual;
                if (cliente.getMisViajeCliente().size() > 1) {
                    for (ViajeCliente actual2 : cliente.getMisViajeCliente()) {
                        for (PlanViaje actual3 : actual2.getViaje().getMisPlanViaje()) {
                            Plan plan = actual3.getPlan();
                            for (ActividadPlan actual4 : plan.getMisActividadPlan()) {
                                if (actual4.getActividadTuristica().getId() == idActividad && !planesResultado.contains(plan)) {
                                    planesResultado.add(plan);
                                }
                            }
                        }
                    }
                }
            }
        }
        return planesResultado;
    }

    // 11. Promedio de habitaciones reservadas por hotel (en viajes aéreos y terrestres)
    public double reporte11PromedioHabitacionesPorHotel() {
        int totalReservas = 0;
        int totalHoteles = this.misHoteles.size();
        if (totalHoteles == 0) {
            return 0;
        }

        for (Viaje actual : this.misViajes) {
            boolean tieneAereo = false;
            boolean tieneTerrestre = false;

            for (Itinerario actual2 : actual.getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() != null) {
                    if (actual2.getVuelo().getVehiculo() instanceof Aeronave) {
                        tieneAereo = true;
                    }
                    if (actual2.getVuelo().getVehiculo() instanceof Carro) {
                        tieneTerrestre = true;
                    }
                }
            }

            if (tieneAereo && tieneTerrestre) {
                for (Itinerario actual2 : actual.getMisItinerarios()) {
                    totalReservas += actual2.getMisItinerarioHabitacion().size();
                }
            }
        }
        return (double) totalReservas / totalHoteles;
    }

    // 12. Cantidad de carros diferentes del cliente con más viajes
    public int reporte12CarrosDiferentesClienteMasViajes() {
        Cliente clienteTop = null;
        int maxViajes = -1;

        for (Usuario actual : this.misUsuarios) {
            if (actual instanceof Cliente) {
                Cliente c = (Cliente) actual;
                if (c.getMisViajeCliente().size() > maxViajes) {
                    maxViajes = c.getMisViajeCliente().size();
                    clienteTop = c;
                }
            }
        }
        if (clienteTop == null) {
            return 0;
        }

        LinkedList<Carro> carrosUnicos = new LinkedList<>();
        for (ViajeCliente actual : clienteTop.getMisViajeCliente()) {
            for (Itinerario actual2 : actual.getViaje().getMisItinerarios()) {
                if (actual2.getVuelo() != null && actual2.getVuelo().getVehiculo() instanceof Carro) {
                    Carro carro = (Carro) actual2.getVuelo().getVehiculo();
                    if (!carrosUnicos.contains(carro)) {
                        carrosUnicos.add(carro);
                    }
                }
            }
        }
        return carrosUnicos.size();
    }
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LinkedList<Usuario> getMisUsuarios() {
        return misUsuarios;
    }

    public void setMisUsuarios(LinkedList<Usuario> misUsuarios) {
        this.misUsuarios = misUsuarios;
    }

    public LinkedList<Viaje> getMisViajes() {
        return misViajes;
    }

    public void setMisViajes(LinkedList<Viaje> misViajes) {
        this.misViajes = misViajes;
    }

    public LinkedList<Municipio> getMisMunicipios() {
        return misMunicipios;
    }

    public void setMisMunicipios(LinkedList<Municipio> misMunicipios) {
        this.misMunicipios = misMunicipios;
    }

    public LinkedList<Aerolinea> getMisAerolineas() {
        return misAerolineas;
    }

    public void setMisAerolineas(LinkedList<Aerolinea> misAerolineas) {
        this.misAerolineas = misAerolineas;
    }

    public LinkedList<Hotel> getMisHotels() {
        return misHoteles;
    }

    public void setMisHotels(LinkedList<Hotel> misHotels) {
        this.misHoteles = misHoteles;
    }

    public LinkedList<Plan> getMisPlanes() {
        return misPlanes;
    }

    public void setMisPlanes(LinkedList<Plan> misPlanes) {
        this.misPlanes = misPlanes;
    }

    public LinkedList<Hotel> getMisHoteles() {
        return misHoteles;
    }

    public void setMisHoteles(LinkedList<Hotel> misHoteles) {
        this.misHoteles = misHoteles;
    }

    public LinkedList<ActividadTuristica> getMisActividadesTuristicas() {
        return misActividadesTuristicas;
    }

    public void setMisActividadesTuristicas(LinkedList<ActividadTuristica> misActividadesTuristicas) {
        this.misActividadesTuristicas = misActividadesTuristicas;
    }

    public LinkedList<Trayecto> getMisTrayectos() {
        return misTrayectos;
    }

    public void setMisTrayectos(LinkedList<Trayecto> misTrayectos) {
        this.misTrayectos = misTrayectos;
    }

    public LinkedList<Aeronave> getMisAeronaves() {
        return misAeronaves;
    }

    public void setMisAeronaves(LinkedList<Aeronave> misAeronaves) {
        this.misAeronaves = misAeronaves;
    }

}
