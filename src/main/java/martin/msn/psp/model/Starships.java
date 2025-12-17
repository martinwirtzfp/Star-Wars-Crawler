package martin.msn.psp.model;

import java.util.List;

public class Starships {
    String name;
    String model;
    String manufacturer;
    String cost_in_credits;
    String length;
    String max_atmosphering_speed;
    List<Characters> crew;
    List<Characters> passengers;
    String cargo_capacity;
    String consumables;
    String hyperdrive_rating;
    String MGLT;
    String starship_class;
    List<Characters> pilots;
    List<Movie> films;
    String created;
    String edited;
    String url;

  @Override
    public String toString() {
        return "Starships [name=" + name + ", model=" + model + ", manufacturer=" + manufacturer + ", cost_in_credits=" + cost_in_credits + ", length=" + length + ", max_atmosphering_speed=" + max_atmosphering_speed + ", crew=" + crew + ", passengers=" + passengers + ", cargo_capacity=" + cargo_capacity + ", consumables=" + consumables + ", hyperdrive_rating=" + hyperdrive_rating + ", MGLT=" + MGLT + ", starship_class=" + starship_class + ", pilots=" + pilots + ", films=" + films + ", created=" + created + ", edited=" + edited + ", url=" + url + "]";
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

    public List<Characters> getCrew() {
        return crew;
    }

    public void setCrew(List<Characters> crew) {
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

    public String getHyperdrive_rating() {
        return hyperdrive_rating;
    }

    public void setHyperdrive_rating(String hyperdrive_rating) {
        this.hyperdrive_rating = hyperdrive_rating;
    }

    public String getMGLT() {
        return MGLT;
    }

    public void setMGLT(String MGLT) {
        this.MGLT = MGLT;
    }

    public String getStarship_class() {
        return starship_class;
    }

    public void setStarship_class(String starship_class) {
        this.starship_class = starship_class;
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
