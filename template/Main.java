import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) throws IOException {

        if (args.length > 1 || (args.length == 1 && !args[0].equals("--test") && !args[0].equals("--input"))) {
            System.err.println("Usage: java Main.java [--test | --input]");
            System.exit(2);
        }

        boolean test = args.length == 0 || args[0].equals("--test");
        Path directory = dayDirectory();
        String dayFolder = directory.getFileName().toString();
        String yearFolder = directory.getParent().getFileName().toString();
        int year = Integer.parseInt(yearFolder);
        int day = Integer.parseInt(dayFolder.substring("Day-".length()));
        List<String> input = loadInput(directory, test);

        // Header
        System.out.printf("=== Advent of Code %d | Day %02d ===%n", year, day);
        System.out.println("Mode: " + (test ? "Test" : "Input"));
        System.out.println();

        // Part 1
        long start = System.nanoTime();
        Object result1 = part1(input);
        long end = System.nanoTime();

        System.out.println("Part 1: " + result1);
        printTime(start, end);

        // Part 2
        start = System.nanoTime();
        Object result2 = part2(input);
        end = System.nanoTime();

        System.out.println("Part 2: " + result2);
        printTime(start, end);
    }

    // ==================== PART 1 ====================

    private static Object part1(List<String> input) {

        // TODO: Solve Part 1

        return "Pending";
    }

    // ==================== PART 2 ====================

    private static Object part2(List<String> input) {

        // TODO: Solve Part 2

        return "Pending";
    }

    // ==================== INPUT =====================

    private static Path dayDirectory() throws IOException {
        String sourceFile = System.getProperty("jdk.launcher.sourcefile");
        Path directory = sourceFile == null
                ? Path.of("").toAbsolutePath()
                : Path.of(sourceFile).toAbsolutePath().normalize().getParent();

        if (isDayDirectory(directory)) {
            return directory;
        }

        // A compiled launch has no source path. Resolve it only if the choice is unique.
        if (sourceFile == null) {
            try (Stream<Path> paths = Files.find(directory, 2,
                    (path, attributes) -> attributes.isDirectory()
                            && isDayDirectory(path) && Files.isRegularFile(path.resolve("Main.java")))) {
                List<Path> days = paths.limit(2).collect(Collectors.toList());
                if (days.size() == 1) {
                    return days.get(0);
                }
            }
        }

        throw new IOException("Cannot determine the Advent of Code day from " + directory
                + ". Set the working directory to the day folder or launch its Main.java directly.");
    }

    private static boolean isDayDirectory(Path directory) {
        return directory != null && directory.getNameCount() >= 2
                && directory.getFileName().toString().matches("Day-[0-9]{2}")
                && directory.getParent().getFileName().toString().matches("[0-9]{4}");
    }

    private static List<String> loadInput(Path directory, boolean test) throws IOException {
        Path path = directory.resolve(test ? "test.txt" : "input.txt");

        if (!Files.exists(path)) {
            throw new IOException(
                    "Input file not found: " + path.toAbsolutePath()
            );
        }

        List<String> lines = Files.readAllLines(path);
        if (lines.stream().allMatch(String::isBlank)) {
            throw new IOException("Input file is empty: " + path.toAbsolutePath());
        }
        return lines;
    }

    // ==================== TIMER =====================

    private static void printTime(long start, long end) {

        double elapsed = (end - start) / 1_000_000.0;
        System.out.printf("Time: %.3f ms%n%n", elapsed);
    }
}
