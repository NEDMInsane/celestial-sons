package celestialsons.entity.orbitalbodies;


import java.util.UUID;

public class Moon extends OrbitalBodies {
    private int size;
    private String resources;
    
    public Moon(UUID id, String name){
        super(id, name);
        
    }
    
    public Moon(UUID id, String name, int size, String resources){
        super(id, name);
        this. size = size;
        this.resources = resources;
        
    }
    
}
