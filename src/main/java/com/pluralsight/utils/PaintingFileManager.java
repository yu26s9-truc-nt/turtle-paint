package com.pluralsight.utils;

import com.pluralsight.models.Drawable;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.List;

public class PaintingFileManager {
    private final File file;

    public PaintingFileManager(File file) {
        this.file = file;
    }

    public List<Drawable> loadDrawables() {
        if (!file.exists()) {
            return null;
        }

        try {
            FileReader fr = new FileReader(file);
            BufferedReader br = new BufferedReader(fr);

            String line = br.readLine();
            String[] parts = line.split("\\|");
            Dealership dealership = new Dealership(parts);

            while ((line = br.readLine()) != null) {
                parts = line.split("\\|");
                Vehicle vehicle = new Vehicle(parts);
                dealership.addVehicle(vehicle);
            }

            br.close();
            fr.close();
            return dealership;
        } catch (Exception e) {
            System.out.println("Error reading dealership file: " + e.getMessage());
            return null;
        }
    }

    public void saveDealership(Dealership dealership) {
        try {
            FileWriter fw = new FileWriter(file, false);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(dealership.toFileFormat() + "\n");

            for (Vehicle v : dealership.getAllVehicles()) {
                bw.write(v.toFileFormat() + "\n");
            }

            bw.close();
            fw.close();
        } catch (Exception e) {
            System.out.println("Error saving dealership file: " + e.getMessage());
        }
    }
}
