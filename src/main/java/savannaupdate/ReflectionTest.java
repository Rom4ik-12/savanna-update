package savannaupdate;
import net.minecraft.world.level.storage.ValueOutput;
public class ReflectionTest {
    public static void print(ValueOutput out) {
        for (java.lang.reflect.Method m : ValueOutput.class.getMethods()) {
            System.out.println(m.getName() + " " + m.getParameterTypes()[0].getName());
        }
    }
}
