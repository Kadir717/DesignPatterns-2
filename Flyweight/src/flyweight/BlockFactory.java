package flyweight;


import java.util.HashMap;
import java.util.Map;

public class BlockFactory {

    private static final Map<String, Block> blocks = new HashMap<>();

    public static Block getBlock(String type, String texture) {

        String key = type + "_" + texture;

        if (!blocks.containsKey(key)) {
            blocks.put(key, new ConcreteBlock(type, texture));
            System.out.println("Creating new block: " + type);
        }

        return blocks.get(key);
    }
}
