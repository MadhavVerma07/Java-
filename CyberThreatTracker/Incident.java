public class Incident extends BaseEntity {
    private String title;
    private String categoryName;
    private String severity;
    private String affectedAsset;
    private String status;

    public Incident(int id, String title, String categoryName, String severity, String affectedAsset, String status) {
        super(id);
        this.title = title;
        this.categoryName = categoryName;
        this.severity = severity;
        this.affectedAsset = affectedAsset;
        this.status = status;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public String getAffectedAsset() { return affectedAsset; }
    public void setAffectedAsset(String affectedAsset) { this.affectedAsset = affectedAsset; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String getSummary() {
        return "[" + severity + "] " + title + " on " + affectedAsset + " (" + status + ")";
    }
}
