package martin.msn.psp.model;

import java.util.List;

public class Vehicles {
    String name;
    String model;
    String manufacturer;
    String cost_in_credits;
    String length;
    String max_atmosphering_speed;
    String crew;
    List<Characters> passengers;
    String cargo_capacity;
    String consumables;
    String vehicle_class;
    List<Characters> pilots;
    List<Movie> films;
    String created;
    String edited;
    String url;

    @Override
    public String toString() {
        return "Vehicles [name=" + name + ", model=" + model + ", manufacturer=" + manufacturer + ", cost_in_credits=" + cost_in_credits + ", length=" + length + ", max_atmosphering_speed=" + max_atmosphering_speed + ", crew=" + crew + ", passengers=" + passengers + ", cargo_capacity=" + cargo_capacity + ", consumables=" + consumables + ", vehicle_class=" + vehicle_class + ", pilots=" + pilots + ", films=" + films + ", created=" + created + ", edited=" + edited + ", url=" + url + "]";
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getCost_in_credits() {
        return cost_in_credits;
    }

    public void setCost_in_credits(String cost_in_credits) {
        this.cost_in_credits = cost_in_credits;
    }

    public String getLength() {
        return length;
    }

    public void setLength(String length) {
        this.length = length;
    }

    public String getMax_atmosphering_speed() {
        return max_atmosphering_speed;
    }

    public void setMax_atmosphering_speed(String max_atmosphering_speed) {
        this.max_atmosphering_speed = max_atmosphering_speed;
    }

    public String getCrew() {
        return crew;
    }

    public void setCrew(String crew) {
        this.crew = crew;
    }

    public List<Characters> getPassengers() {
        return passengers;
    }

    public void setPassengers(List<Characters> passengers) {
        this.passengers = passengers;
    }

    public String getCargo_capacity() {
        return cargo_capacity;
    }

    public void setCargo_capacity(String cargo_capacity) {
        this.cargo_capacity = cargo_capacity;
    }

    public String getConsumables() {
        return consumables;
    }

    public void setConsumables(String consumables) {
        this.consumables = consumables;
    }

    public String getVehicle_class() {
        return vehicle_class;
    }

    public void setVehicle_class(String vehicle_class) {
        this.vehicle_class = vehicle_class;
    }

    public List<Characters> getPilots() {
        return pilots;
    }

    public void setPilots(List<Characters> pilots) {
        this.pilots = pilots;
    }

    public List<Movie> getFilms() {
        return films;
    }

    public void setFilms(List<Movie> films) {
        this.films = films;
    }

    public String getCreated() {
        return created;
    }

    public void setCreated(String created) {
        this.created = created;
    }

    public String getEdited() {
        return edited;
    }

    public void setEdited(String edited) {
        this.edited = edited;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
