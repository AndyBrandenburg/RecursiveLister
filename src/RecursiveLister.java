import java.io.File;

public class RecursiveLister {
    public static String directoryLister(File root){
        StringBuilder sb = new StringBuilder();
        recursiveDirLister(root, sb);
        return sb.toString();


    }

    public static void recursiveDirLister(File file, StringBuilder sb){
        sb.append(file.getAbsolutePath()).append("\n");

        if (file.isDirectory()) {
            for (File f : file.listFiles()) {
                recursiveDirLister(f, sb);
            }
        }



    }
}
