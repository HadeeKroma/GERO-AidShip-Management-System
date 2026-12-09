
package edu.utsa.cs3443.kis702_lab4.model;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Manages aid ships and CSV file operations.
 */
public class AidShipManager {

    private ArrayList<AidShip> aidShips;

    private static final String FILE_PATH =
            "data/aid_ships.csv";

    private static final String HEADER =
            "name,registrationNumber,tonnage,crewSize,"
                    + "port,aidType,aidCapacity,hasHelipad";

    /**
     * Constructs an empty ship manager.
     */
    public AidShipManager() {
        aidShips = new ArrayList<>();
    }

    /** @return a copy of the ship list */
    public ArrayList<AidShip> getAidShips() {
        return new ArrayList<>(aidShips);
    }

    /** @param aidShips updated ship list */
    public void setAidShips(ArrayList<AidShip> aidShips) {
        this.aidShips = new ArrayList<>(aidShips);
    }

    /**
     * Loads aid ships from the CSV file.
     *
     * @throws IOException if reading fails
     */
    public void loadAidShips() throws IOException {

        ArrayList<AidShip> loadedShips = new ArrayList<>();

        try (BufferedReader reader =
                     Files.newBufferedReader(Path.of(FILE_PATH))) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                if (lineNumber == 1
                        && line.trim().equalsIgnoreCase(HEADER)) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length != 8) {

                    throw new IOException(
                            "Invalid ship data on line "
                                    + lineNumber);
                }

                for (String value : data) {

                    if (value.isBlank()) {

                        throw new IOException(
                                "Missing ship information on line "
                                        + lineNumber);
                    }
                }

                try {

                    String name = data[0].trim();

                    String registrationNumber =
                            data[1].trim();

                    double tonnage =
                            Double.parseDouble(data[2].trim());

                    int crewSize =
                            Integer.parseInt(data[3].trim());

                    String port = data[4].trim();

                    String aidType = data[5].trim();

                    int aidCapacity =
                            Integer.parseInt(data[6].trim());

                    String helipadValue = data[7].trim();

                    if (!helipadValue.equalsIgnoreCase("true")
                            && !helipadValue.equalsIgnoreCase("false")) {

                        throw new IllegalArgumentException(
                                "Invalid helipad value.");
                    }

                    boolean hasHelipad =
                            Boolean.parseBoolean(helipadValue);

                    AidShip ship = new AidShip(
                            name,
                            registrationNumber,
                            tonnage,
                            crewSize,
                            port,
                            aidType,
                            aidCapacity,
                            hasHelipad
                    );

                    loadedShips.add(ship);

                } catch (IllegalArgumentException e) {

                    throw new IOException(
                            "Invalid ship information on line "
                                    + lineNumber, e);
                }
            }
        }

        aidShips = loadedShips;
    }

    /**
     * Finds a ship by its registration number.
     *
     * @param registrationNumber registration number
     * @return matching ship or null
     */
    public AidShip findAidShip(String registrationNumber) {

        for (AidShip ship : aidShips) {

            if (ship.getRegistrationNumber()
                    .equalsIgnoreCase(registrationNumber)) {

                return ship;
            }
        }

        return null;
    }

    /**
     * Deletes a ship and saves the updated list.
     *
     * @param registrationNumber registration number
     * @return true if deleted, otherwise false
     * @throws IOException if saving fails
     */
    public boolean deleteAidShip(String registrationNumber)
            throws IOException {

        AidShip ship = findAidShip(registrationNumber);

        if (ship == null) {
            return false;
        }

        int index = aidShips.indexOf(ship);

        aidShips.remove(ship);

        try {

            saveAidShips();

        } catch (IOException e) {

            aidShips.add(index, ship);
            throw e;
        }

        return true;
    }

    /**
     * Saves all aid ships to the CSV file.
     *
     * @throws IOException if writing fails
     */
    public void saveAidShips() throws IOException {

        Path target = Path.of(FILE_PATH);

        Path temporary = Files.createTempFile(
                target.getParent(), "ships-", ".tmp");

        try {

            try (BufferedWriter writer =
                         Files.newBufferedWriter(temporary)) {

                writer.write(HEADER);
                writer.newLine();

                for (AidShip ship : aidShips) {

                    writer.write(ship.toCSV());
                    writer.newLine();
                }
            }

            Files.move(
                    temporary,
                    target,
                    StandardCopyOption.REPLACE_EXISTING);

        } finally {

            Files.deleteIfExists(temporary);
        }
    }

    /**
     * Sorts ships alphabetically by name.
     */
    public void sortByName() {

        aidShips.sort(Comparator.comparing(
                AidShip::getName,
                String.CASE_INSENSITIVE_ORDER));
    }

    /**
     * Sorts ships by registration number.
     */
    public void sortByRegistrationNumber() {

        aidShips.sort(Comparator.comparing(
                AidShip::getRegistrationNumber,
                String.CASE_INSENSITIVE_ORDER));
    }

    /** @return summary of the ship collection */
    @Override
    public String toString() {

        return "Total aid ships: " + aidShips.size();
    }
}
