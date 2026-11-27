public class Joint {
    public Bone parentBone;
    public Bone childBone;
    public double restLength;
    public double minAngle;
    public double maxAngle;

    public Joint(Bone parent, Bone child, double minAngle, double maxAngle) {
        this.parentBone = parent;
        this.childBone = child;
        this.minAngle = minAngle;
        this.maxAngle = maxAngle;

        double dx = child.posX - parent.posX;
        double dy = child.posY - parent.posY;
        double dz = child.posZ - parent.posZ;
        this.restLength = Math.sqrt(dx * dx + dy * dy + dz * dz);
    }
}