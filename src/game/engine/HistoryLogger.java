package game.engine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

public class HistoryLogger {
    public static boolean generateFileLogger(List<GameMove> history, String directoryPath) throws IOException {
        if (directoryPath == null || directoryPath.trim().isEmpty()) {
            System.out.println("Directory path can't be null or empty");
            return false;
        }
        try {
            String filename = generateFileName(history.size());
            Path filePath = Paths.get(directoryPath, filename);
            if (!Files.exists(filePath)) {
                Files.createDirectories(filePath.getParent());
            }
            List<String> lines = history.stream()
                    .map(GameMove::toString)
                    .collect(Collectors.toList());
            Files.write(filePath, lines);
            System.out.println("File written to: " + filePath);
            return true;
        } catch (java.nio.file.InvalidPathException e) {
            System.err.println("Path format " + e.getInput() + " is invalid");
        } catch (IOException e) {
            System.err.println("Error format or access : " + e.getMessage());
        }
        return false;
    }

    private static String generateFileName(int countMoves) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH_mm");
        return now.format(dtf) + "_" + countMoves + ".txt";
    }
}
