package managers;

import models.MusicBand;
import utility.XmlParser;

import java.io.InputStreamReader;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.PriorityQueue;
import java.util.stream.Collectors;

/**
 * The type Collection manager.
 */
public class CollectionManager {
    private PriorityQueue<MusicBand> collection;
    private ZonedDateTime initDate;
    private FileManager fileManager;
    private IdGenerator idGenerator;

    /**
     * Instantiates a new Collection manager.
     *
     * @param fileManager the file manager
     */
    public CollectionManager(FileManager fileManager) {
        this.collection = new PriorityQueue<>();
        this.initDate = ZonedDateTime.now();
        this.fileManager = fileManager;
        this.idGenerator = new IdGenerator();
    }

    /**
     * Load.
     */
    public void load() {
        try {
            String xml = fileManager.read();
            InputStreamReader reader = new InputStreamReader(
                    new java.io.ByteArrayInputStream(xml.getBytes("UTF-8")), "UTF-8"
            );
            collection = XmlParser.fromXml(reader);
            collection.stream()
                    .mapToInt(MusicBand::getId)
                    .max()
                    .ifPresent(idGenerator::setID);
        } catch (Exception e) {
            System.out.println("Warning: could not load collection: " + e.getMessage());
            collection = new PriorityQueue<>();
        }
    }

    /**
     * Save.
     */
    public void save() {
        String xml = XmlParser.toXml(collection);
        fileManager.write(xml);
    }

    /**
     * Add.
     *
     * @param band the band
     */
    public void add(MusicBand band) {
        band.setId(idGenerator.generateId());
        band.setCreationDate(ZonedDateTime.now());
        collection.add(band);
    }

    /**
     * Gets by id.
     *
     * @param id the id
     * @return the by id
     */
    public MusicBand getById(int id) {
        return collection.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * Update by id boolean.
     *
     * @param id      the id
     * @param updated the updated
     * @return the boolean
     */
    public boolean updateById(int id, MusicBand updated) {
        MusicBand existing = getById(id);
        if (existing == null) return false;
        collection.remove(existing);
        updated.setId(id);
        updated.setCreationDate(existing.getCreationDate());
        collection.add(updated);
        return true;
    }

    /**
     * Remove by id boolean.
     *
     * @param id the id
     * @return the boolean
     */
    public boolean removeById(int id) {
        return collection.removeIf(b -> b.getId() == id);
    }

    /**
     * Clear.
     */
    public void clear() {
        collection.clear();
    }

    /**
     * Head music band.
     *
     * @return the music band
     */
    public MusicBand head() {
        return collection.peek();
    }

    /**
     * Remove head music band.
     *
     * @return the music band
     */
    public MusicBand removeHead() {
        return collection.poll();
    }

    /**
     * Remove lower.
     *
     * @param band the band
     */
    public void removeLower(MusicBand band) {
        collection.removeIf(b -> b.compareTo(band) < 0);
    }

    /**
     * Sum of participants long.
     *
     * @return the long
     */
    public long sumOfParticipants() {
        return collection.stream()
                .mapToLong(MusicBand::getNumberOfParticipants)
                .sum();
    }

    /**
     * Filter starts with list.
     *
     * @param prefix the prefix
     * @return the list
     */
    public List<MusicBand> filterStartsWith(String prefix) {
        return collection.stream()
                .filter(b -> b.getName().toLowerCase().startsWith(prefix.toLowerCase()))
                .collect(Collectors.toList());
    }

    /**
     * Unique participants list.
     *
     * @return the list
     */
    public List<Long> uniqueParticipants() {
        return collection.stream()
                .map(MusicBand::getNumberOfParticipants)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Gets info.
     *
     * @return the info
     */
    public String getInfo() {
        return "Type: " + collection.getClass().getName() + "\n" +
                "Init date: " + initDate + "\n" +
                "Size: " + collection.size();
    }

    /**
     * Gets all.
     *
     * @return the all
     */
    public List<MusicBand> getAll() {
        return collection.stream()
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Size int.
     *
     * @return the int
     */
    public int size() {
        return collection.size();
    }
}