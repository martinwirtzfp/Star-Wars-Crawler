package martin.msn.psp.model;

import java.util.List;

public class Movie {

    String title;
    int episode_id;
    String opening_crawl;
    String director;
    String producer;
    String release_date;
    List<Characters> characters;
    List<Planets> planets;
    List<Starships> starships;
    List<Vehicles> vehicles;
    List<Species> species;
    String created;
    String edited;
    String url;

    @Override
    public String toString() {
        return "Movie{" +
                "\n  title='" + title + '\'' +
                ",\n  episode_id=" + episode_id +
                ",\n  director='" + director + '\'' +
                ",\n  producer='" + producer + '\'' +
                ",\n  release_date='" + release_date + '\'' +
                ",\n  characters=" + characters +
                ",\n  planets=" + planets.size() + " planetas" +
                ",\n  starships=" + starships.size() + " naves" +
                ",\n  vehicles=" + vehicles.size() + " vehículos" +
                ",\n  species=" + species.size() + " especies" +
                ",\n  created='" + created + '\'' +
                ",\n  edited='" + edited + '\'' +
                "\n}";
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getEpisode_id() {
        return episode_id;
    }

    public void setEpisode_id(int episode_id) {
        this.episode_id = episode_id;
    }

    public String getOpening_crawl() {
        return opening_crawl;
    }

    public void setOpening_crawl(String opening_crawl) {
        this.opening_crawl = opening_crawl;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getProducer() {
        return producer;
    }

    public void setProducer(String producer) {
        this.producer = producer;
    }

    public String getRelease_date() {
        return release_date;
    }

    public void setRelease_date(String release_date) {
        this.release_date = release_date;
    }

    public List<Characters> getCharacters() {
        return characters;
    }

    public void setCharacters(List<Characters> characters) {
        this.characters = characters;
    }

    public List<Planets> getPlanets() {
        return planets;
    }

    public void setPlanets(List<Planets> planets) {
        this.planets = planets;
    }

    public List<Starships> getStarships() {
        return starships;
    }

    public void setStarships(List<Starships> starships) {
        this.starships = starships;
    }

    public List<Vehicles> getVehicles() {
        return vehicles;
    }

    public void setVehicles(List<Vehicles> vehicles) {
        this.vehicles = vehicles;
    }

    public List<Species> getSpecies() {
        return species;
    }

    public void setSpecies(List<Species> species) {
        this.species = species;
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
