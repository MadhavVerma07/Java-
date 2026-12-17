import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Database {
    private final List<Incident> incidents = new ArrayList<>();
    private int nextId = 1;

    public synchronized boolean insertIncident(Incident incident) {
        incident.setId(nextId++);
        incidents.add(incident);
        return true;
    }

    public synchronized List<Incident> getIncidents(String keyword) {
        String query = keyword == null ? "" : keyword.trim().toLowerCase(Locale.ROOT);
        List<Incident> matches = new ArrayList<>();
        for (Incident incident : incidents) {
            if (query.isEmpty()
                    || contains(incident.getTitle(), query)
                    || contains(incident.getAffectedAsset(), query)
                    || contains(incident.getCategoryName(), query)) {
                matches.add(incident);
            }
        }
        return matches;
    }

    public synchronized boolean updateIncident(Incident updatedIncident) {
        for (int i = 0; i < incidents.size(); i++) {
            if (incidents.get(i).getId() == updatedIncident.getId()) {
                incidents.set(i, updatedIncident);
                return true;
            }
        }
        return false;
    }

    public synchronized boolean deleteIncident(int id) {
        return incidents.removeIf(incident -> incident.getId() == id);
    }

    private boolean contains(String value, String query) {
        return value != null && value.toLowerCase(Locale.ROOT).contains(query);
    }
}
