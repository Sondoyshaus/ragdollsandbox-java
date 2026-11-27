import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RagdollViewer extends JPanel {
    private List<Bone> bones;
    private List<Joint> joints;

    public RagdollViewer(List<Bone> bones, List<Joint> joints) {
        this.bones = bones;
        this.joints = joints;
        setBackground(Color.DARK_GRAY);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int screenWidth = getWidth();
        int screenHeight = getHeight();
        int groundY = screenHeight - 120;

        // Draw ground line
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.setStroke(new BasicStroke(2));
        g2d.drawLine(50, groundY, screenWidth - 50, groundY);

        // Draw Skeleton Bones (Lines connecting joints)
        g2d.setColor(Color.YELLOW);
        g2d.setStroke(new BasicStroke(4));
        for (Joint joint : joints) {
            int pX = (int) (screenWidth / 2 + joint.parentBone.posX * 80);
            int pY = (int) (groundY - (joint.parentBone.posY * 80));
            int cX = (int) (screenWidth / 2 + joint.childBone.posX * 80);
            int cY = (int) (groundY - (joint.childBone.posY * 80));

            g2d.drawLine(pX, pY, cX, cY);
        }

        // Draw Joints/Bones (Circles & Labels)
        for (int i = 0; i < bones.size(); i++) {
            Bone bone = bones.get(i);
            int screenX = (int) (screenWidth / 2 + bone.posX * 80);
            int screenY = (int) (groundY - (bone.posY * 80));

            g2d.setColor(Color.CYAN);
            g2d.fillOval(screenX - 10, screenY - 10, 20, 20);
            
            g2d.setColor(Color.WHITE);
            g2d.setFont(new Font("SansSerif", Font.BOLD, 12));
            int offsetX = (i % 2 == 0) ? 15 : -75;
            int offsetY = (i * 20) - 15;
            g2d.drawString(bone.name, screenX + offsetX, screenY + offsetY);
        }
    }

    public static void solveConstraints(List<Joint> joints) {
        for (Joint joint : joints) {
            Bone p = joint.parentBone;
            Bone c = joint.childBone;

            double dx = c.posX - p.posX;
            double dy = c.posY - p.posY;
            double dz = c.posZ - p.posZ;
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);

            if (distance == 0) continue;

            double difference = (distance - joint.restLength) / distance;
            double totalMass = p.mass + c.mass;
            double pRatio = c.mass / totalMass;
            double cRatio = p.mass / totalMass;

            p.posX += dx * pRatio * difference;
            p.posY += dy * pRatio * difference;
            c.posX -= dx * cRatio * difference;
            c.posY -= dy * cRatio * difference;
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Java Ragdoll Sandbox Viewer");
        List<Bone> bones = new ArrayList<>();
        List<Joint> joints = new ArrayList<>();
        
        // Initial upright posture
        Bone hips = new Bone("Hips", 15.0, 0.2, 0.0, 2.0, 0.0);
        Bone spine = new Bone("Spine", 10.0, 0.2, 0.0, 3.2, 0.0);
        Bone leftThigh = new Bone("LeftThigh", 8.0, 0.2, -0.5, 1.2, 0.0);
        
        bones.add(hips);
        bones.add(spine);
        bones.add(leftThigh);

        joints.add(new Joint(hips, spine, -20.0, 20.0));
        joints.add(new Joint(hips, leftThigh, -45.0, 45.0));

        RagdollViewer panel = new RagdollViewer(bones, joints);
        frame.add(panel);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        double deltaTime = 0.016;
        double gravity = -9.81;
        double groundLevel = 0.0;

        Timer timer = new Timer(16, e -> {
            // 1. Apply gravity & velocity
            for (Bone bone : bones) {
                bone.addForce(0.0, bone.mass * gravity, 0.0);
                bone.updatePhysics(deltaTime);
            }
            
            // 2. Solve structural distance constraints
            for (int iter = 0; iter < 10; iter++) {
                solveConstraints(joints);
            }

            // 3. Enforce ground collision AFTER constraints
            for (Bone bone : bones) {
                if (bone.posY - bone.radius < groundLevel) {
                    bone.posY = groundLevel + bone.radius;
                    bone.velY = -bone.velY * 0.2; // Damped bounce
                    bone.velX *= 0.8; // Friction
                }
            }

            panel.repaint();
        });
        timer.start();
    }
}