import java.util.ArrayList;
import java.util.List;

public class Bone {
    public String name;
    public double mass;
    public double radius;
    public double posX, posY, posZ;
    public double velX, velY, velZ;
    public double forceX, forceY, forceZ;
    public List<Joint> connectedJoints;

    public Bone(String name, double mass, double radius, double x, double y, double z) {
        this.name = name;
        this.mass = mass;
        this.radius = radius;
        this.posX = x;
        this.posY = y;
        this.posZ = z;
        this.velX = 0.0;
        this.velY = 0.0;
        this.velZ = 0.0;
        this.connectedJoints = new ArrayList<>();
    }

    public void addForce(double fx, double fy, double fz) {
        this.forceX += fx;
        this.forceY += fy;
        this.forceZ += fz;
    }

    public void updatePhysics(double dt) {
        double accelX = forceX / mass;
        double accelY = forceY / mass;
        double accelZ = forceZ / mass;

        velX += accelX * dt;
        velY += accelY * dt;
        velZ += accelZ * dt;

        posX += velX * dt;
        posY += velY * dt;
        posZ += velZ * dt;

        forceX = 0.0;
        forceY = 0.0;
        forceZ = 0.0;
    }
}