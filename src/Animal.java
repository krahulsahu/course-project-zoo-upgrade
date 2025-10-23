import java.io.Serializable;

public abstract class Animal implements Serializable {
    private String nameOfAnimal;
    private int age;
    private int height;
    private int weight;

    public Animal(String nameOfAnimal) {
        this.nameOfAnimal = nameOfAnimal;
    }

    public String getNameOfAnimal() { return nameOfAnimal; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }
    public int getWeight() { return weight; }
    public void setWeight(int weight) { this.weight = weight; }

    public abstract void eatingFood();
    public abstract void eatingCompleted();
}
