package flyweight;

public class ConcreteBlock implements Block {

    private String type;
    private String texture;

    public ConcreteBlock(String type, String texture) {
        this.type = type;
        this.texture = texture;
    }

    @Override
    public void display(int x, int y, int z) {
        System.out.println(
                type + " block with " + texture +
                        " texture at (" + x + ", " + y + ", " + z + ")"
        );
    }
}
