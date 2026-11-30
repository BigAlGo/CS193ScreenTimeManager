package storageTypes;

public class ProcessConfiguration {
    private String windowName;
    private String processTitle;
    private String type;
    private String category;

    /// Pass in null for any
    public ProcessConfiguration(String windowName, String processTitle, String type, String category) {
        this.windowName = windowName;
        this.processTitle = processTitle;
        this.type = type;
        this.category = category;
        if (processTitle == null || type == null) {
            throw new IllegalArgumentException("Must pass in a type and processTitle ");
        }
    }


    public boolean doesWindowNameExist() {
        return windowName != null;
    }
    public boolean doesProcessTitleExist() {
        return true;
    }
    public boolean doesTypeExist() {
        return true;
    }
    public boolean doesCategoryExist() {
        return category != null;
    }


    // Typical getter and setter methods below
    public String getProcessTitle() {
        return processTitle;
    }
    public String getWindowName() {
        return windowName;
    }
    public String getType() {
        return type;
    }
    public String getCategory() {
        return category;
    }
    public void setProcessTitle(String processTitle) {
        this.processTitle = processTitle;
    }
    public void setWindowName(String windowName) {
        this.windowName = windowName;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setCategory(String category) {
        this.category = category;
    }

    /// Formats each data point with 10 spaces
    @Override
    public String toString() {
        return String.format("%-10s | %-10s | %-10s | %-10s", windowName, processTitle, type, category);
    }

}
