package celestialsons.entity.ship;

import java.util.HashMap;
import java.util.UUID;

import celestialsons.entity.Entity;
import main.java.celestialsons.DimensionalPosition;

/*
Ships operate in 3 different ways
Impulse - Used for near orbital body travel
Sub-Light(Harmonic Drive) - Used for intrasystem travel
Warp/Jump - Used for interstellar travel
*/
public class Ship extends Entity {
    private String shipType = "";
    private final HashMap<String, Integer> shipSpecialties = new HashMap<>();
    
    private int hardPoints = 0;
    private int launcherSlots = 0;
    private int turretSlots = 0;
    
    private int shieldHitpoints = 0;
    private int hullHitpoints = 0;
    private int structureHitpoints = 0;
    
    private int impulseMaxSpeed = 0;
    private int harmonicMaxSpeed = 0;
    private final int jumpDriveDist = 0; //Lightyears
    
    private final DimensionalPosition velocity = new DimensionalPosition(0.0, 0.0, 0.0);
    private final DimensionalPosition currentPosition = new DimensionalPosition(0.0, 0.0, 0.0);
    private final DimensionalPosition radarCrossSection = new DimensionalPosition(10.0, 10.0, 10.0);
    
    public void update(){
        currentPosition.add(velocity);
    }
    
    //private HashMap<String, Modification> shipModifications = new HashMap<>();
    
    public Ship(){
        //This is just a template and shouldn't be used.
        super(UUID.randomUUID(), "EscapePod");
        this.shipType = "Escape Pod";
        
        this.shieldHitpoints = 100;
        this.hullHitpoints = 200;
        this.structureHitpoints = 200;
        
        this.impulseMaxSpeed = 700;
        this.harmonicMaxSpeed = 1200;
    }
    
    public Ship(UUID id, String name, String shipType, int hardPoints, int launcherSlots, int turretSlots){
        super(id, name);
        this.shipType = shipType;
        this.hardPoints = hardPoints;
        this.launcherSlots = launcherSlots;
        this.turretSlots = turretSlots;
    }
    
    public String getShipType() { return this.shipType; }
    public void setShipType(String shipType) { this.shipType = shipType; }
    public HashMap<String, Integer> getShipSpecialties() { return this.shipSpecialties; }
    public int getHardpoints() { return this.hardPoints; }
    public int getLauncherSlots() { return this.launcherSlots; }
    public int getTurretSlots() { return this.turretSlots; }
    public int getShieldHitpoints() { return this.shieldHitpoints; }
    public int getHullHitpoints() { return this.hullHitpoints; }
    public int getStructureHitpoints() { return this.structureHitpoints; }
    public int getImpulseMaxSpeed() { return this.impulseMaxSpeed; }
    public int getHarmonicMaxSpeed() { return this.harmonicMaxSpeed; }
    public int getJumpDriveDist() { return this.jumpDriveDist; }
}
