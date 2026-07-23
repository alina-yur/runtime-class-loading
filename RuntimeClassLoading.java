import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Path;

public class RuntimeClassLoading {

    public static void main(String[] args) throws Exception {
        URL classDirectory = Path.of("runtime-classes").toUri().toURL();
        var loader = new URLClassLoader(new URL[]{classDirectory});
        Class<?> type = Class.forName(args[0], true, loader);
        System.out.println(type.getMethod("message").invoke(null));
    }
}
