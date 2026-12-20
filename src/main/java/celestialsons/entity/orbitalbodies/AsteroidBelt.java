package celestialsons.entity.orbitalbodies;

import java.util.UUID;

public class AsteroidBelt extends OrbitalBodies {
    /**
     * Asteroid belts contain a main type of mineral,
     * but has chances to spawn other types as well.
     */
    
    final String asteroidType;

    public AsteroidBelt(UUID id, String name){
        super(id, name);
        this.asteroidType = "Titanium";
    }
    
    public AsteroidBelt(UUID id, String name, String asteroidType){
        super(id, name);
        this.asteroidType = asteroidType;
    }
    
    public void buildAsteroidField(){
        //TODO: Create an asteroid feild made mostly of the asteroidType
    }
    
    
    
    public String getAsteroidType(){return this.asteroidType;}
}
