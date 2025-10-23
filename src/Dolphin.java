import java.io.Serializable;

public class Dolphin extends Animal implements Swim, Serializable {
    private String color;
    private int swimmingSpeed;

    public Dolphin() {
        super("Dolphin");
    }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }
    public int getSwimmingSpeed() { return swimmingSpeed; }
    public void setSwimmingSpeed(int swimmingSpeed) { this.swimmingSpeed = swimmingSpeed; }

    @Override
    public void eatingFood() {
        System.out.println("Dolphin: I am eating small fish.");
    }

    @Override
    public void eatingCompleted() {
        System.out.println("Dolphin: I have eaten small fish.");
    }

    @Override
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed " + swimmingSpeed + " mph");
    }

    @Override
    public String toString() {
        return "Dolphin{" +
                "color='" + color + '\'' +
                ", swimmingSpeed=" + swimmingSpeed +
                '}';
    }
}
