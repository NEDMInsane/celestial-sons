package celestialsons.entity.ship;

import java.util.UUID;

public class MiningShip extends Ship{
    
    public MiningShip(){
        super(UUID.randomUUID(), "MiningShip", "Mining Ship", 2,0,2);
        
    }
}
