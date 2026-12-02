package hexlet.code;

import static hexlet.code.core.Parser.parse;

import hexlet.code.core.Differencer;
import hexlet.code.formatters.Formatter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.apache.tika.Tika;

public class Differ {
    public static String generate(String filepath1, String filepath2, String formatName)
            throws Exception {
        Path path1 = Path.of(filepath1);
        Path path2 = Path.of(filepath2);
        Tika tika = new Tika();
        String type1 = tika.detect(path1);
        String type2 = tika.detect(path2);
        Map<String, Object> map1 = parse(getFileContent(path1), type1);
        Map<String, Object> map2 = parse(getFileContent(path2), type2);
        TreeMap<String, List<Object>> result = Differencer.computeDifference(map1, map2);

        return Formatter.format(result, formatName);
    }

    public static String generate(String filepath1, String filepath2) throws Exception {
        return generate(filepath1, filepath2, "stylish");
    }

    public static String getFileContent(Path filepath) throws Exception {
        return Files.readString(filepath);
    }
}
