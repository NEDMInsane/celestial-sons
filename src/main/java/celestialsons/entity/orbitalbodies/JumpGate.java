package celestialsons.entity.orbitalbodies;

import main.java.celestialsons.DimensionalPosition;
import java.util.UUID;

public class JumpGate extends OrbitalBodies {
    public JumpGate(UUID id, String name) {
        super(id, name);
        System.out.println("JumpGate created, requires position. JumpGate name: " + name);
    }

    public JumpGate(Star star, UUID id, DimensionalPosition gridPosition) {
        super(id, String.format("%s, Jump Gate", star));
        super.setPosition(gridPosition);
    }
}
