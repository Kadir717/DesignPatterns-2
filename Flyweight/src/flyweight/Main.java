package flyweight;


public class Main {

    public static void main(String[] args) {

        Block grass1 = BlockFactory.getBlock("Grass", "Green");
        grass1.display(0, 0, 0);

        Block grass2 = BlockFactory.getBlock("Grass", "Green");
        grass2.display(1, 0, 0);

        Block stone1 = BlockFactory.getBlock("Stone", "Gray");
        stone1.display(2, 0, 0);

        Block stone2 = BlockFactory.getBlock("Stone", "Gray");
        stone2.display(3, 0, 0);
    }
}
