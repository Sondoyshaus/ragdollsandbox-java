public class Joint {
    public Bone parentBone;
    public Bone childBone;
    public double minAngle;
    public double maxAngle;

    public Joint(Bone parent, Bone child, double minAngle, double maxAngle) {
        this.parentBone = parent;
        this.childBone = child;
        this.minAngle = minAngle;
        this.maxAngle = maxAngle;
    }
}