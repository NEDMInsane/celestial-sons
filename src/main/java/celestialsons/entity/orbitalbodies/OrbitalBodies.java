package celestialsons.entity.orbitalbodies;

import celestialsons.entity.Entity;
import main.java.celestialsons.DimensionalPosition;

import java.util.UUID;

public class OrbitalBodies extends Entity {
    // PLANETS MOVE(maybe)!?
    //private DimensionalPosition velocity = new DimensionalPosition(0.0, 0.0, 0.0);
    private DimensionalPosition startingPosition = new DimensionalPosition(0.0, 0.0, 0.0);
    private DimensionalPosition position = new DimensionalPosition(0.0, 0.0, 0.0);



    public DimensionalPosition getStartingPosition(){
        return this.startingPosition;
    }
    public void setStartingPosition(DimensionalPosition position){
        this.startingPosition = position;
    }
    public DimensionalPosition getPosition(){
        return this.position;
    }
    public void setPosition(DimensionalPosition position){
        this.position = position;
    }

    public OrbitalBodies(UUID id, String name) {
        super(id, name);
    }

    public String getName() { return super.getName(); }
}
