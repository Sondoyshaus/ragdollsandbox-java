import java.util.ArrayList;
import java.util.List;

public class RagdollSandbox {
    public static void main(String[] args) {
        Bone hips = new Bone("Hips", 15.0, 0.0, 2.0, 0.0);
        Bone spine = new Bone("Spine", 10.0, 0.0, 2.2, 0.0);
        Bone leftThigh = new Bone("LeftThigh", 8.0, -0.2, 1.8, 0.0);

        List<Bone> bones = new ArrayList<>();
        bones.add(hips);
        bones.add(spine);
        bones.add(leftThigh);

        Joint spineJoint = new Joint(hips, spine, -20.0, 20.0);
        Joint leftHipJoint = new Joint(hips, leftThigh, -45.0, 45.0);

        hips.connectedJoints.add(spineJoint);
        hips.connectedJoints.add(leftHipJoint);

        double deltaTime = 0.016; 
        double gravity = -9.81;
        double groundLevel = 0.0;

        System.out.println("Starting Ragdoll Physics Simulation...\n");

        for (int frame = 1; frame <= 5; frame++) {
            System.out.println("--- Frame " + frame + " ---");
            for (Bone bone : bones) {
                bone.addForce(0.0, bone.mass * gravity, 0.0);
                bone.updatePhysics(deltaTime, groundLevel);

                System.out.printf("Bone: %-10s | Pos: (%.2f, %.2f, %.2f)\n", 
                    bone.name, bone.posX, bone.posY, bone.posZ);
            }
        }
    }
}