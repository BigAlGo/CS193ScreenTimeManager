package storageTypes;

public class ProcessConfiguration {
    private String windowTitle;
    private String processName;
    private String type;
    private String category;

    /// Pass in null for any
    public ProcessConfiguration(String windowTitle, String processName, String type, String category) {
        this.windowTitle = windowTitle;
        this.processName = processName;
        this.type = type;
        this.category = category;
        if (processName == null || type == null) {
            throw new IllegalArgumentException("Must pass in a type and processTitle ");
        }
    }


    public boolean doesWindowTitleExist() {
        return windowTitle != null;
    }
    public boolean doesProcessNameExist() {
        return true;
    }
    public boolean doesTypeExist() {
        return true;
    }
    public boolean doesCategoryExist() {
        return category != null;
    }


    // Typical getter and setter methods below
    public String getProcessName() {
        return processName;
    }
    public String getWindowTitle() {
        return windowTitle;
    }
    public String getType() {
        return type;
    }
    public String getCategory() {
        return category;
    }
    public void setProcessName(String processName) {
        this.processName = processName;
    }
    public void setWindowTitle(String windowTitle) {
        this.windowTitle = windowTitle;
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
        return String.format("%-10s | %-10s | %-10s | %-10s", windowTitle, processName, type, category);
    }

}
