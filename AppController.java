import java.util.List;

public class AppController {
    private final WhaleRepository repository;

    public AppController(Database db) {
        repository = new WhaleRepository(db);
    }

    public boolean addWhale(String id, String scientificName, List<String> commonNames,
                            double length, double weight, String status, List<String> habitats) {
        try {
            ConservationStatus cs = ConservationStatus.valueOf(status.toUpperCase().replace(" ", "_"));
            Whale whale = new Whale(id, scientificName, commonNames, length, weight, cs, habitats);
            return repository.addWhale(whale);
        } catch (Exception e) {
            System.out.println("Failed to add whale: " + e.getMessage());
            return false;
        }
    }

    public boolean removeWhale(String id) {
        return repository.removeWhale(id);
    }

    public boolean updateWhale(String id, String scientificName, List<String> commonNames,
                               double length, double weight, String status, List<String> habitats) {
        Whale existing = repository.getWhaleById(id);
        if (existing == null) return false;

        try {
            ConservationStatus cs = ConservationStatus.valueOf(status.toUpperCase().replace(" ", "_"));
            Whale updated = new Whale(id, scientificName, commonNames, length, weight, cs, habitats);
            return repository.updateWhale(id, updated);
        } catch (Exception e) {
            System.out.println("Failed to update whale: " + e.getMessage());
            return false;
        }
    }

    public void displayAll() {
        List<Whale> whales = repository.getAllWhales();
        if (whales.isEmpty()) {
            System.out.println("\nNo whales yet! Add some first.");
            return;
        }
        for (Whale w : whales) {
            System.out.println(w);
        }
    }

    public void conservationOverview() {
        List<Whale> whales = repository.getAllWhales();
        if (whales.isEmpty()) {
            System.out.println("\nNo whales yet! Add some first.");
            return;
        }

        System.out.println("\n<====== Conservation Overview ======>\n");
        for (ConservationStatus cs : ConservationStatus.values()) {
            List<String> species = whales.stream()
                    .filter(w -> w.getConservationStatus() == cs)
                    .map(Whale::getScientificName)
                    .toList();
            System.out.println(cs + " (" + species.size() + "): " + String.join(", ", species));
        }
    }

    // getters for MenuUI
    public List<Whale> getAllWhales() {
        return repository.getAllWhales();
    }

    public Whale getWhaleById(String id) {
        return repository.getWhaleById(id);
    }
}
