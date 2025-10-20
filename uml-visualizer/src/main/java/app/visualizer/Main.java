package app.visualizer;

import app.visualizer.parse.JavaExtractor;
import app.visualizer.render.PlantUmlRenderer;
import app.visualizer.model.UmlModel;

import java.nio.file.*;
import java.nio.file.StandardOpenOption;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java -jar uml-visualizer.jar <path-to-src> [out.puml]");
            return;
        }
        Path src = Paths.get(args[0]);
        Path out = Paths.get(args.length >= 2 ? args[1] : "diagram.puml");

        UmlModel model = new JavaExtractor().extract(src);
        String puml = new PlantUmlRenderer().toPlantUml(model);
        Files.writeString(out, puml, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
        System.out.println("Wrote " + out.toAbsolutePath());
        System.out.println("Open with PlantUML or render via: plantuml " + out.getFileName());
    }
}
